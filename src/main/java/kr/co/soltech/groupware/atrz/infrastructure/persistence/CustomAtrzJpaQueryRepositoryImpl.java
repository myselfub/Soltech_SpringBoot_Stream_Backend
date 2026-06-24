package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 결재 커스텀 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzJpaQueryRepositoryImpl implements CustomAtrzJpaQueryRepository {
	/***
	 * 결재 SQL 프로바이더
	 */
	private final AtrzSqlProvider atrzSqlProvider;

	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 페이징 개수 커스텀 레파지토리 인터페이스
	 */
	private final CustomCntRepository customCntRepository;

	/***
	 * 결재 목록 조회
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Page<AtrzResponse> srchAtrz(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.drftrId()) ? " AND drftr_id = :drftrId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.docSeCd()) ? " AND doc_se_cd = :docSeCd \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atrzSttsSeCd()) ? " AND atrz_stts_se_cd = :atrzSttsSeCd \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.drftBgngYmd()) && !ObjectUtils.isEmpty(dto.drftEndYmd())
				? " AND drft_ymd BETWEEN :drftBgngYmd AND :drftEndYmd \r\n"
				: "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.docTtl()) ? " AND doc_ttl LIKE '%' || :docTtl || '%' \r\n" : "");

		String queryStr = atrzSqlProvider.atrzInitList("", "", "", "") + """
				SELECT
					doc_no AS doc_no,
					doc_se_cd AS doc_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table cmmn_tbl
						WHERE
							cmmn_tbl.use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1000'
							AND cmmn_cd_id = atrz_tbl.doc_se_cd
					) AS doc_se_nm,
					drft_ymd AS drft_ymd,
					drftr_id AS drftr_id,
					(
						SELECT
							user_nm
						FROM
							user_table user_tbl
						WHERE
							user_tbl.use_yn = 'Y'
							AND user_id = atrz_tbl.drftr_id
					) AS drftr_nm,
					doc_ttl AS doc_ttl,
					atrz_stts_se_cd AS atrz_stts_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table cmmn_tbl
						WHERE
							cmmn_tbl.use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1001'
							AND cmmn_cd_id = atrz_tbl.atrz_stts_se_cd
					) AS atrz_stts_se_nm,
					atrz_data AS atrz_data,
					(
						SELECT
							count(opnn_id)
						FROM
							atrz_opnn_table
						WHERE
							use_yn = 'Y'
							AND doc_no = atrz_tbl.doc_no
					) AS atrz_opnn_cnt,
					(
						CASE
							WHEN EXISTS(
								SELECT
									doc_no
								FROM
									atrz_init_list
								WHERE
									doc_no = atrz_tbl.doc_no
									AND infos_key = 'file_id'
							)
							THEN 'Y'
							ELSE 'N'
						END
					) AS file_yn,
					use_yn AS use_yn,
					TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtr_id AS rgtr_id,
					TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfr_id AS mdfr_id
				FROM
					atrz_table atrz_tbl
				WHERE
					use_yn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					doc_no DESC
				""";
		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					atrz_table atrz_tbl
				WHERE
					use_yn = 'Y'
				""" + whereQuery.toString();
		Query countQuery = entityManager
				.createNativeQuery(countQueryStr.stripIndent().replace("\t", " ").replace("\n", " "), Long.class);

		if (!ObjectUtils.isEmpty(dto.drftrId())) {
			query.setParameter("drftrId", dto.drftrId());
			countQuery.setParameter("drftrId", dto.drftrId());
		}
		if (!ObjectUtils.isEmpty(dto.docSeCd())) {
			query.setParameter("docSeCd", dto.docSeCd());
			countQuery.setParameter("docSeCd", dto.docSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.atrzSttsSeCd())) {
			query.setParameter("atrzSttsSeCd", dto.atrzSttsSeCd());
			countQuery.setParameter("atrzSttsSeCd", dto.atrzSttsSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.drftBgngYmd()) && !ObjectUtils.isEmpty(dto.drftEndYmd())) {
			query.setParameter("drftBgngYmd", dto.drftBgngYmd());
			query.setParameter("drftEndYmd", dto.drftEndYmd());
			countQuery.setParameter("drftBgngYmd", dto.drftBgngYmd());
			countQuery.setParameter("drftEndYmd", dto.drftEndYmd());
		}
		if (!ObjectUtils.isEmpty(dto.docTtl())) {
			query.setParameter("docTtl", dto.docTtl());
			countQuery.setParameter("docTtl", dto.docTtl());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			query.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			query.setMaxResults(pageable.getPageSize());
		}

		List<Map> queryResult = query.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		Map<String, Object> atrzData = null;
		for (Map map : queryResult) {
			if (map.get("atrz_data") instanceof String) {
				atrzData = objectMapper.readValue((String) map.get("atrz_data"), Map.class);
			} else {
				atrzData = (Map<String, Object>) map.get("atrz_data");
			}
			map.put("atrz_data", atrzData);
		}

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getAtrzCnt(countQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtrzResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtrzResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 결재 상세 조회
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public AtrzResponse findAtrz(AtrzFindQuery dto) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.aprvrId())
				? " AND (drftr_id = :aprvrId OR (infos_key = 'aprvr_id' AND infos_value = :aprvrId)) \r\n"
				: "");

		String queryStr = atrzSqlProvider.atrzInitList("", "", "", "")
				+ """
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
							(
								WITH RECURSIVE dept_hierarchy AS (
									SELECT
										cmmn_cd_id AS cmmn_cd_id,
										cmmn_cd_nm AS cmmn_cd_nm,
										cmmn_cd_up_id AS cmmn_cd_up_id,
										cmmn_cd_nm::varchar(1000) AS user_whol_dept_nm
									FROM
										cmmn_cd_table
									WHERE
										use_yn = 'Y'
										AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
										AND cmmn_cd_id != '000000' /*** (CD) 솔텍시스템 */
									UNION ALL
									SELECT
										dh.cmmn_cd_id AS cmmn_cd_id,
										dh.cmmn_cd_nm AS cmmn_cd_nm,
										dept_tbl.cmmn_cd_up_id AS cmmn_cd_up_id,
										(dept_tbl.cmmn_cd_nm || ' > ' || dh.user_whol_dept_nm)::varchar(1000) AS user_whol_dept_nm
									FROM (
										SELECT
											cmmn_cd_id,
											cmmn_cd_nm,
											cmmn_cd_up_id
										FROM
											cmmn_cd_table
										WHERE
											use_yn = 'Y'
											AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
											AND cmmn_cd_id != '000000' /*** (CD) 솔텍시스템 */
									) dept_tbl
									JOIN
										dept_hierarchy dh
									ON
										dept_tbl.cmmn_cd_id = dh.cmmn_cd_up_id
								)
								SELECT
									user_whol_dept_nm
								FROM
									dept_hierarchy
								WHERE
									cmmn_cd_id = (
										SELECT
											user_dept_se_cd
										FROM
											user_table
										WHERE
											user_table.use_yn = 'Y'
											AND user_id = atrz_tbl.drftr_id
									)
								ORDER BY
									LENGTH(user_whol_dept_nm) DESC
								LIMIT 1
							) AS drftr_whol_dept_nm,
							(
								SELECT
									cmmn_cd_nm
								FROM
									cmmn_cd_table
								WHERE
									use_yn = 'Y'
									AND cmmn_cd_clsf_id = '[ORG_CODE]_0001'
									AND cmmn_cd_id = (
										SELECT
											user_jbgd_se_cd
										FROM
											user_table
										WHERE
											user_table.use_yn = 'Y'
											AND user_id = atrz_tbl.drftr_id
									)
							) AS drftr_jbgd_se_nm,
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
							(
								SELECT
									JSONB_OBJECT_AGG(fields_key,
										CASE
											WHEN fields_key LIKE '%_info%' AND user_tbl.user_id IS NOT NULL
											THEN fields_value ||
												JSONB_BUILD_OBJECT(
													'aprvr_nm', COALESCE(user_tbl.user_nm, ''),
													'aprvr_dept_se_cd', COALESCE(user_tbl.user_dept_se_cd, ''),
													'aprvr_dept_se_nm', COALESCE(user_tbl.user_dept_se_nm, ''),
													'aprvr_jbgd_se_cd', COALESCE(user_tbl.user_jbgd_se_cd, ''),
													'aprvr_jbgd_se_nm', COALESCE(user_tbl.user_jbgd_se_nm, '')
												)
											ELSE fields_value
										END
									)
								FROM
									JSONB_EACH(atrz_tbl.atrz_data) AS FIELDS_KV(fields_key, fields_value)
								LEFT JOIN (
									SELECT
										user_id,
										user_nm,
										user_dept_se_cd,
										(
											SELECT
												cmmn_cd_nm
											FROM
												cmmn_cd_table
											WHERE
												use_yn = 'Y'
												AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
												AND cmmn_cd_id = user_dept_se_cd
										) AS user_dept_se_nm,
										user_jbgd_se_cd,
										(
											SELECT
												cmmn_cd_nm
											FROM
												cmmn_cd_table
											WHERE
												use_yn = 'Y'
												AND cmmn_cd_clsf_id = '[ORG_CODE]_0001'
												AND cmmn_cd_id = user_jbgd_se_cd
										) AS user_jbgd_se_nm
									FROM
										user_table
								) user_tbl
								ON
									(fields_value ->> 'aprvr_id') = user_tbl.user_id
							)::jsonb AS atrz_data,
							use_yn AS use_yn,
							TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
							rgtr_id AS rgtr_id,
							TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
							mdfr_id AS mdfr_id
						FROM
							atrz_table atrz_tbl
						WHERE
							doc_no = :docNo
							AND EXISTS (
								SELECT
									'Y'
								FROM
									atrz_init_list
								WHERE
									doc_no = :docNo
									"""
				+ whereQuery.toString() + """
							)
						""";

		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("docNo", dto.docNo());
		if (!ObjectUtils.isEmpty(dto.aprvrId())) {
			query.setParameter("aprvrId", dto.aprvrId());
		}

		List<Map> queryResultList = query.getResultList();
		Map queryResult = queryResultList.stream().findFirst().orElse(null);
		if (ObjectUtils.isEmpty(queryResult)) {
			return null;
		}

		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		Map<String, Object> atrzData = null;
		if (queryResult.get("atrz_data") instanceof String) {
			atrzData = objectMapper.readValue((String) queryResult.get("atrz_data"), Map.class);
		} else {
			atrzData = (Map<String, Object>) queryResult.get("atrz_data");
		}
		queryResult.put("atrz_data", atrzData);

		return objectMapper.convertValue(queryResult, new TypeReference<AtrzResponse>() {
		});
	}

	/***
	 * 신규 등록시 다음으로 등록 될 문서 번호 조회
	 */
	@Override
	public String findMaxDocNo(String year) throws Exception {
		String queryStr = """
					WITH max_doc_no_list AS (
						SELECT
							COALESCE(MAX(doc_no), :year || '-0000') AS max_doc_no
						FROM
							atrz_table
						WHERE
							doc_no LIKE :year || '\\-%'
					)
					SELECT
						CONCAT(SUBSTRING(max_doc_no FROM 1 FOR 4), '-', LPAD(CAST(CAST(SUBSTRING(max_doc_no FROM 6) AS INTEGER) + 1 AS TEXT), 4, '0'))
					FROM
						max_doc_no_list
				""";

		return (String) entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), String.class)
				.setParameter("year", year).getSingleResult();
	}

	/***
	 * 결재 완료 목록 조회
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Page<AtrzResponse> srchAtrzCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.aprvrId()) ? " AND aprvr_id = :aprvrId \r\n" : "");

		String fieldsKey = "atrz_info%";
		String infosKey = "atrz_dt";
		String queryStr = atrzSqlProvider.atrzInitList(fieldsKey, "", infosKey, "") + """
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
					atrz_data_key AS atrz_data_key,
					aprvr_id AS aprvr_id,
					(
						SELECT
							user_nm
						FROM
							user_table
						WHERE
							user_table.use_yn = 'Y'
							AND user_id = atrz_tbl.aprvr_id
					) AS aprvr_nm,
					atrz_dt AS atrz_dt,
					(
						SELECT
							count(opnn_id)
						FROM
							atrz_opnn_table
						WHERE
							use_yn = 'Y'
							AND doc_no = atrz_tbl.doc_no
					) AS atrz_opnn_cnt,
					(
						CASE
							WHEN EXISTS(
								SELECT
									doc_no
								FROM
									atrz_init_list
								WHERE
									doc_no = atrz_tbl.doc_no
									AND infos_key = 'file_id'
							)
							THEN 'Y'
							ELSE 'N'
						END
					) AS file_yn,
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
						MAX((fields_value::jsonb ->> 'atrz_dt')) AS atrz_dt,
						MAX(use_yn) AS use_yn,
						MAX(reg_dt) AS reg_dt,
						MAX(rgtr_id) AS rgtr_id,
						MAX(mdfcn_dt) AS mdfcn_dt,
						MAX(mdfr_id) AS mdfr_id
					FROM
						atrz_init_list
					WHERE
						infos_value IS NOT NULL
						AND TRIM(infos_value) != ''
					GROUP BY
						doc_no,
						fields_key
				) atrz_tbl
				WHERE
					1 = 1
					AND atrz_data_key != 'atrz_info1'
					""" + whereQuery.toString() + """
				ORDER BY
					doc_no DESC
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		String countQueryStr = atrzSqlProvider.atrzInitList(fieldsKey, "", infosKey, "") + """
				SELECT
					COUNT(1)
				FROM (
					SELECT
						doc_no AS doc_no,
						fields_key AS atrz_data_key,
						MAX((fields_value::jsonb ->> 'aprvr_id')) AS aprvr_id
					FROM
						atrz_init_list
					WHERE
						infos_value IS NOT NULL
						AND TRIM(infos_value) != ''
					GROUP BY
						doc_no,
						fields_key
				) atrz_tbl
				WHERE
					1 = 1
					AND atrz_data_key != 'atrz_info1'
				""" + whereQuery.toString();
		Query countQuery = entityManager
				.createNativeQuery(countQueryStr.stripIndent().replace("\t", " ").replace("\n", " "), Long.class);

		query.setParameter("fieldsKey", fieldsKey);
		countQuery.setParameter("fieldsKey", fieldsKey);
		query.setParameter("infosKey", infosKey);
		countQuery.setParameter("infosKey", infosKey);
		if (!ObjectUtils.isEmpty(dto.aprvrId())) {
			query.setParameter("aprvrId", dto.aprvrId());
			countQuery.setParameter("aprvrId", dto.aprvrId());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			query.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			query.setMaxResults(pageable.getPageSize());
		}

		List<Map> queryResult = query.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getAtrzCmptnCnt(countQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtrzResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtrzResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 결재 미완료 목록 조회
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Page<AtrzResponse> srchAtrzUnCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.aprvrId()) ? " AND aprvr_id = :aprvrId \r\n" : "");

		String fieldsKey = "atrz_info%";
		String infosKey = "atrz_dt";
		String queryStr = atrzSqlProvider.atrzInitList(fieldsKey, "", infosKey, "") + """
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
							AND user_id = atrz_tbl.aprvr_id
					) AS aprvr_nm,
					(
						SELECT
							count(opnn_id)
						FROM
							atrz_opnn_table
						WHERE
							use_yn = 'Y'
							AND doc_no = atrz_tbl.doc_no
					) AS atrz_opnn_cnt,
					(
						CASE
							WHEN EXISTS(
								SELECT
									doc_no
								FROM
									atrz_init_list
								WHERE
									doc_no = atrz_tbl.doc_no
									AND infos_key = 'file_id'
							)
							THEN 'Y'
							ELSE 'N'
						END
					) AS file_yn,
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
						atrz_init_list
					WHERE
						atrz_stts_se_cd = '00000' /*** (CD) 진행중 */
						AND (
							infos_value IS NULL
							OR TRIM(infos_value) = ''
						)
					GROUP BY
						doc_no,
						fields_key
				) atrz_tbl
				WHERE
					1 = 1
					AND atrz_data_key != 'atrz_info1'
					AND atrz_data_key = (
						SELECT
							MIN(fields_key) AS fields_key
						FROM
							atrz_init_list
						WHERE
							atrz_stts_se_cd = '00000' /*** (CD) 진행중 */
							AND (
								infos_value IS NULL
								OR TRIM(infos_value) = ''
							)
							AND doc_no = atrz_tbl.doc_no
						GROUP BY
							doc_no
					)
				""" + whereQuery.toString() + """
				ORDER BY
						doc_no DESC
					""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		String countQueryStr = atrzSqlProvider.atrzInitList(fieldsKey, "", infosKey, "") + """
				SELECT
					COUNT(1)
				FROM (
					SELECT
						doc_no AS doc_no,
						fields_key AS atrz_data_key,
						MAX((fields_value::jsonb ->> 'aprvr_id')) AS aprvr_id
					FROM
						atrz_init_list
					WHERE
						atrz_stts_se_cd = '00000' /*** (CD) 진행중 */
						AND (
							infos_value IS NULL
							OR TRIM(infos_value) = ''
						)
					GROUP BY
						doc_no,
						fields_key
				) atrz_tbl
				WHERE
					1 = 1
					AND atrz_data_key != 'atrz_info1'
					AND atrz_data_key = (
						SELECT
							MIN(fields_key) AS fields_key
						FROM
							atrz_init_list
						WHERE
							atrz_stts_se_cd = '00000' /*** (CD) 진행중 */
							AND (
								infos_value IS NULL
								OR TRIM(infos_value) = ''
							)
							AND doc_no = atrz_tbl.doc_no
						GROUP BY
							doc_no
					)
				""" + whereQuery.toString();
		Query countQuery = entityManager
				.createNativeQuery(countQueryStr.stripIndent().replace("\t", " ").replace("\n", " "), Long.class);

		query.setParameter("fieldsKey", fieldsKey);
		countQuery.setParameter("fieldsKey", fieldsKey);
		query.setParameter("infosKey", infosKey);
		countQuery.setParameter("infosKey", infosKey);
		if (!ObjectUtils.isEmpty(dto.aprvrId())) {
			query.setParameter("aprvrId", dto.aprvrId());
			countQuery.setParameter("aprvrId", dto.aprvrId());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			query.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			query.setMaxResults(pageable.getPageSize());
		}

		List<Map> queryResult = query.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getAtrzUnCmptnCnt(countQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtrzResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtrzResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 결재 데이터의 JSON을 Key값으로 조회하여 Map으로 파싱
	 */
	@SuppressWarnings("unchecked")
	public List<Map<String, Object>> srchAtrzData(String fieldsKey, String fieldsValue, String infosKey,
			String infosValue) throws Exception {
		String queryStr = atrzSqlProvider.atrzInitList(fieldsKey, fieldsValue, infosKey, infosValue) + """
				SELECT
					doc_no AS doc_no,
					fields_key AS fields_key,
					fields_value AS fields_value,
					infos_key AS infos_key,
					infos_value AS infos_value
				FROM
					atrz_init_list
				ORDER BY
					doc_no DESC
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);
		if (!ObjectUtils.isEmpty(fieldsKey)) {
			query.setParameter("fieldsKey", fieldsKey);
		}
		if (!ObjectUtils.isEmpty(fieldsValue)) {
			query.setParameter("fieldsValue", fieldsValue);
		}
		if (!ObjectUtils.isEmpty(infosKey)) {
			query.setParameter("infosKey", infosKey);
		}
		if (!ObjectUtils.isEmpty(infosValue)) {
			query.setParameter("infosValue", infosValue);
		}

		return query.getResultList();
	}
}