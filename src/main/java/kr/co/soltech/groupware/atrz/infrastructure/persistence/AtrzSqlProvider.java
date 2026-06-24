package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

/***
 * 결재 SQL 프로바이더
 */
@Component
public class AtrzSqlProvider {
	/***
	 * 결재 공통 WITH문
	 * 
	 * @param fieldsKey   필드키
	 * @param fieldsValue 필드값
	 * @param infosKey    정보키
	 * @param infosValue  정보값
	 * @return
	 * @throws Exception
	 */
	public String atrzInitList(String fieldsKey, String fieldsValue, String infosKey, String infosValue)
			throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(fieldsKey) ? " AND fields_key LIKE :fieldsKey\r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(fieldsValue) ? " AND fields_value LIKE :fieldsValue \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(infosKey) ? " AND infos_key LIKE :infosKey \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(infosValue) ? " AND infos_value LIKE :infosValue \r\n" : "");

		String queryStr = """
				WITH atrz_init_list AS (
					/*** 에러 방지를 포함한 JSONB를 필드화 */
					SELECT
						doc_no AS doc_no,
						doc_se_cd AS doc_se_cd,
						(
							SELECT
								cmmn_cd_nm
							FROM
								cmmn_cd_table
							WHERE
								cmmn_cd_table.use_yn = 'Y'
								AND cmmn_cd_clsf_id = '[ORG_CODE]_1000'
								AND cmmn_cd_id = atrz_tbl.doc_se_cd
						) AS doc_se_nm,
						drft_ymd AS drft_ymd,
						drftr_id AS drftr_id,
						(
							SELECT
								user_nm
							FROM
								user_table
							WHERE
								user_table.use_yn = 'Y'
								AND user_id = atrz_tbl.drftr_id
						) AS drftr_nm,
						doc_ttl AS doc_ttl,
						atrz_stts_se_cd AS atrz_stts_se_cd,
						(
							SELECT
								cmmn_cd_nm
							FROM
								cmmn_cd_table
							WHERE
								cmmn_cd_table.use_yn = 'Y'
								AND cmmn_cd_clsf_id = '[ORG_CODE]_1001'
								AND cmmn_cd_id = atrz_tbl.atrz_stts_se_cd
						) AS atrz_stts_se_nm,
						atrz_data AS atrz_data,
						fields_key AS fields_key,
						fields_value AS fields_value,
						infos_key AS infos_key,
						infos_value AS infos_value,
						use_yn AS use_yn,
						reg_dt AS reg_dt,
						rgtr_id AS rgtr_id,
						mdfcn_dt AS mdfcn_dt,
						mdfr_id AS mdfr_id
					FROM (
						SELECT
							doc_no AS doc_no,
							doc_se_cd AS doc_se_cd,
							drft_ymd AS drft_ymd,
							drftr_id AS drftr_id,
							doc_ttl AS doc_ttl,
							atrz_stts_se_cd AS atrz_stts_se_cd,
							atrz_data AS atrz_data,
							use_yn AS use_yn,
							TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
							rgtr_id AS rgtr_id,
							TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
							mdfr_id AS mdfr_id
						FROM
							atrz_table
						WHERE
							use_yn = 'Y'
							AND EXISTS (
								SELECT
									'Y'
								FROM
									JSONB_EACH_TEXT(atrz_data) AS FIELDS_KV(fields_key, fields_value)
								WHERE
									1 = 1
					""" + (!ObjectUtils.isEmpty(fieldsKey) ? "AND fields_key LIKE :fieldsKey \r\n" : "\r\n") + """
					)
				) atrz_tbl,
				LATERAL JSONB_EACH_TEXT(atrz_data) AS FIELDS_KV(fields_key, fields_value),
				LATERAL (
					SELECT
						infos_key,
						infos_value
					FROM
						JSONB_EACH_TEXT(
							CASE
								WHEN fields_value ~ '^\\{.*\\}$' THEN fields_value::jsonb
								ELSE '{}'::jsonb
							END
						) AS INFOS_KV(infos_key, infos_value)
					WHERE
						fields_value ~ '^\\{.*\\}$'
					UNION ALL
					SELECT
						NULL AS info_key,
						NULL AS info_value
					WHERE
						fields_value !~ '^\\{.*\\}$'
				) info_tbl
				WHERE
					1 = 1
				""" + whereQuery.toString() + """
				ORDER BY
					doc_no,
					fields_key,
					infos_key
					) \r\n
				""";

		return queryStr;
	}
}