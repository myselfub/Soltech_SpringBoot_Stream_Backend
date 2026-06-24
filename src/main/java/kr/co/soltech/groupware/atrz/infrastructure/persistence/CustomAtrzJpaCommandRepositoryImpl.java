package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;
import lombok.RequiredArgsConstructor;

/***
 * 결재 커스텀 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzJpaCommandRepositoryImpl implements CustomAtrzJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 결재 SQL 프로바이더
	 */
	private AtrzSqlProvider atrzSqlProvider;

	/***
	 * 결재 등록/수정
	 */
	@Override
	public int upsertAtrz(AtrzEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					atrz_table target_tbl
				USING (
					SELECT
						:docNo AS doc_no,
						:docSeCd AS doc_se_cd,
						:drftYmd AS drft_ymd,
						:drftrId AS drftr_id,
						:docTtl AS doc_ttl,
						(:atrzData)::jsonb AS atrz_data,
						:atrzSttsSeCd AS atrz_stts_se_cd,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.doc_no = source_tbl.doc_no
				)
				WHEN MATCHED AND target_tbl.drftr_id = source_tbl.drftr_id THEN
				UPDATE SET
					doc_se_cd = source_tbl.doc_se_cd,
					drft_ymd = source_tbl.drft_ymd,
					drftr_id = source_tbl.drftr_id,
					doc_ttl = source_tbl.doc_ttl,
					atrz_data = source_tbl.atrz_data,
					atrz_stts_se_cd = source_tbl.atrz_stts_se_cd,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED AND drftr_id IS NOT NULL THEN
				INSERT (
					doc_no,
					doc_se_cd,
					drft_ymd,
					drftr_id,
					doc_ttl,
					atrz_data,
					atrz_stts_se_cd,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.doc_no,
					source_tbl.doc_se_cd,
					source_tbl.drft_ymd,
					source_tbl.drftr_id,
					source_tbl.doc_ttl,
					source_tbl.atrz_data,
					source_tbl.atrz_stts_se_cd,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		ObjectMapper objectMapper = new ObjectMapper();
		String atrzData = objectMapper.writeValueAsString(entity.getAtrzData());
		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("docNo", entity.getDocNo()).setParameter("docSeCd", entity.getDocSeCd())
				.setParameter("drftYmd", entity.getDrftYmd()).setParameter("drftrId", entity.getDrftrId())
				.setParameter("docTtl", entity.getDocTtl()).setParameter("atrzData", atrzData)
				.setParameter("atrzSttsSeCd", entity.getAtrzSttsSeCd()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 결재 삭제
	 */
	@Override
	public int delAtrz(AtrzEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					ATRZ_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND docNo = :docNo
					AND drftrId = :drftrId
				""";

		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("docNo", entity.getDocNo()).setParameter("drftrId", entity.getDrftrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 결재 상태 수정
	 */
	@Override
	public int updtAtrzStts(AtrzUpdtSttsCommand dto, String fieldsKey) throws Exception {
		String infosKey = "atrz_dt";

		String queryStr = atrzSqlProvider.atrzInitList(fieldsKey, "", "", "")
				+ """
				, atrz_list AS (
					SELECT
						doc_no AS doc_no,
						doc_se_cd AS doc_se_cd,
						doc_se_nm AS doc_se_nm,
						drft_ymd AS drft_ymd,
						drftr_id AS drftr_id,
						drftr_nm AS drftr_nm,
						doc_ttl AS doc_ttl,
						atrz_stts_se_cd AS atrz_stts_se_cd,
						atrz_stts_se_nm AS atrz_stts_se_nm,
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
					FROM
						atrz_init_list
					WHERE
						infos_key LIKE :infosKey
					ORDER BY
						doc_no,
						fields_key,
						infos_key
				), last_atrz_data_key_list AS (
					/*** 마지막 결재자 찾기 */
					SELECT
						MAX(fields_key) AS last_atrz_data_key
					FROM
						atrz_init_list
					WHERE
						doc_no = :docNo
					GROUP BY
						doc_no
					ORDER BY
						last_atrz_data_key DESC
				), exists_list AS (
					/*** 미결재 목록 */
					SELECT
						DISTINCT ON (doc_no) doc_no AS doc_no,
						doc_se_cd AS doc_se_cd,
						doc_se_nm AS doc_se_nm,
						drft_ymd AS drft_ymd,
						drftr_id AS drftr_id,
						drftr_nm AS drftr_nm,
						doc_ttl AS doc_ttl,
						atrz_stts_se_cd AS atrz_stts_se_cd,
						atrz_stts_se_nm AS atrz_stts_se_nm,
						atrz_data_key AS atrz_data_key,
						aprvr_id AS aprvr_id,
						(
							SELECT
								user_nm
							FROM
								user_table
							WHERE
								user_table.use_yn = 'Y'
								AND user_id = aprvr_id
						) AS aprvr_nm,
						use_yn AS use_yn,
						reg_dt AS reg_dt,
						rgtr_id AS rgtr_id,
						mdfcn_dt AS mdfcn_dt,
						mdfr_id AS mdfr_id
					FROM (
						SELECT
							doc_no AS doc_no,
							MAX(doc_se_cd) AS doc_se_cd,
							MAX(doc_se_nm) AS doc_se_nm,
							MAX(drft_ymd) AS drft_ymd,
							MAX(drftr_id) AS drftr_id,
							MAX(drftr_nm) AS drftr_nm,
							MAX(doc_ttl) AS doc_ttl,
							MAX(atrz_stts_se_cd) AS atrz_stts_se_cd,
							MAX(atrz_stts_se_nm) AS atrz_stts_se_nm,
							fields_key AS atrz_data_key,
							MAX((fields_value::jsonb ->> 'aprvr_id')) AS aprvr_id,
							MAX(use_yn) AS use_yn,
							MAX(reg_dt) AS reg_dt,
							MAX(rgtr_id) AS rgtr_id,
							MAX(mdfcn_dt) AS mdfcn_dt,
							MAX(mdfr_id) AS mdfr_id
						FROM
							atrz_list
						WHERE
							atrz_stts_se_cd = '00000' /*** (CD) 진행중 */
							AND (
								infos_value IS NULL
								OR TRIM(infos_value) = ''
							)
						GROUP BY
							doc_no,
							fields_key
					)
					WHERE
						1 = 1
						AND aprvr_id = :aprvrId
						AND doc_no = :docNo
					ORDER BY
						doc_no DESC,
						atrz_data_key DESC
				)
				UPDATE
					atrz_table
				SET
					atrz_data = jsonb_set(
						jsonb_set(
							atrz_data,
							ARRAY[(SELECT atrz_data_key FROM exists_list LIMIT 1), :infosKey],
							to_jsonb(:atrzDt), true
						),
						ARRAY[(SELECT atrz_data_key FROM exists_list LIMIT 1),
						'atrz_stts_se_cd'],
						to_jsonb(:atrzSttsSeCd), true
					),
					atrz_stts_se_cd = (
						CASE
							WHEN :atrzSttsSeCd = '00020' /*** (CD) 결재 */
								AND (SELECT atrz_data_key FROM exists_list LIMIT 1)
								= (SELECT last_atrz_data_key FROM last_atrz_data_key_list LIMIT 1)
							THEN :atrzSttsSeCd
							WHEN :atrzSttsSeCd = '00020' /*** (CD) 결재 */
								AND (SELECT atrz_data_key FROM exists_list LIMIT 1)
								!= (SELECT last_atrz_data_key FROM last_atrz_data_key_list LIMIT 1)
							THEN '00000' /*** (CD) 진행중 */
							WHEN :atrzSttsSeCd IN (SELECT cmmn_cd_id FROM cmmn_cd_table WHERE cmmn_cd_clsf_id = '[ORG_CODE]_1001')
							THEN :atrzSttsSeCd
							ELSE atrz_stts_se_cd
						END
					),
					mdfcn_dt = :mdfcnDt,
					mdfr_id = :mdfrId
				WHERE
					doc_no = :docNo
					AND EXISTS (
						SELECT
							'Y'
						FROM
							exists_list
					)
					""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("fieldsKey", fieldsKey).setParameter("infosKey", infosKey)
				.setParameter("docNo", dto.docNo()).setParameter("aprvrId", dto.aprvrId())
				.setParameter("atrzDt", dto.atrzDt()).setParameter("atrzSttsSeCd", dto.atrzSttsSeCd())
				.setParameter("mdfcnDt", dto.mdfcnDt()).setParameter("mdfrId", dto.mdfrId());

		return query.executeUpdate();
	}
}