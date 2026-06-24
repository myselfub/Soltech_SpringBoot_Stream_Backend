package kr.co.soltech.groupware.vctn.infrastructure.persistence;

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
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnResponse;
import lombok.RequiredArgsConstructor;

/***
 * 휴가 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomVctnJpaQueryRepositoryImpl implements CustomVctnJpaQueryRepository {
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
	 * 휴가 목록 조회
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Page<VctnResponse> srchVctn(VctnSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.vctnUserId()) ? "AND vctn_user_id = :vctnUserId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.vctnSeCd()) ? "AND vctn_se_cd = :vctnSeCd \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.vctnBgngYmd()) ? "AND vctn_bgng_ymd LIKE '%' || :vctnBgngYmd || '%' \r\n"
						: "");

		String queryStr = """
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
						""" + (!ObjectUtils.isEmpty(dto.vctnUserId()) ? """
				 \r\n AND cmmn_cd_id = (
					SELECT
						user_dept_se_cd
					FROM
						user_table
					WHERE
						use_yn = 'Y'
						AND user_id = :vctnUserId
				) \r\n
				""" : "") + """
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
					vctn_user_id AS vctn_user_id,
					user_tbl.user_nm AS vctn_user_nm,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
							AND cmmn_cd_id = user_tbl.user_dept_se_cd
					) AS user_dept_se_nm,
					(
						SELECT
							user_whol_dept_nm
						FROM
							dept_hierarchy
						WHERE
							cmmn_cd_id = user_tbl.user_dept_se_cd
						ORDER BY
							LENGTH(user_whol_dept_nm) DESC
						LIMIT 1
					) AS user_whol_dept_nm,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0001'
							AND cmmn_cd_id = user_tbl.user_jbgd_se_cd
					) AS user_jbgd_se_nm,
					vctn_se_cd AS vctn_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
							AND cmmn_cd_id = vctn_tbl.vctn_se_cd
					) AS vctn_se_nm,
					vctn_bgng_ymd AS vctn_bgng_ymd,
					vctn_end_ymd AS vctn_end_ymd,
					vctn_use_cnt AS vctn_use_cnt,
					vctn_tbl.atrz_doc_no AS atrz_doc_no,
					atrz_tbl.drft_ymd AS drft_ymd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1001'
							AND cmmn_cd_id = atrz_tbl.atrz_stts_se_cd
					) AS atrz_stts_se_nm,
					vctn_tbl.use_yn AS use_yn,
					TO_CHAR(vctn_tbl.reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					vctn_tbl.rgtr_id AS rgtr_id,
					TO_CHAR(vctn_tbl.mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					vctn_tbl.mdfr_id AS mdfr_id
				FROM
					vctn_table vctn_tbl,
					user_table user_tbl,
					atrz_table atrz_tbl
				WHERE
					vctn_tbl.use_yn = 'Y'
					AND user_tbl.use_yn = 'Y'
					AND atrz_tbl.use_yn = 'Y'
					""" + whereQuery.toString() + """
					AND vctn_tbl.vctn_user_id = user_tbl.user_id
					AND vctn_tbl.atrz_doc_no = atrz_tbl.doc_no
				ORDER BY
					vctn_user_nm,
					vctn_se_cd,
					vctn_bgng_ymd DESC
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		String countQueryStr = """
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
						""" + (!ObjectUtils.isEmpty(dto.vctnUserId()) ? """
				 \r\n AND cmmn_cd_id = (
					SELECT
						user_dept_se_cd
					FROM
						user_table
					WHERE
						use_yn = 'Y'
						AND user_id = :vctnUserId
				) \r\n
				""" : "") + """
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
					COUNT(1)
				FROM
					vctn_table vctn_tbl,
					user_table user_tbl,
					atrz_table atrz_tbl
				WHERE
					vctn_tbl.use_yn = 'Y'
					AND user_tbl.use_yn = 'Y'
					AND atrz_tbl.use_yn = 'Y'
					""" + whereQuery.toString() + """
					AND vctn_tbl.vctn_user_id = user_tbl.user_id
					AND vctn_tbl.atrz_doc_no = atrz_tbl.doc_no
				""";
		Query countQuery = entityManager
				.createNativeQuery(countQueryStr.stripIndent().replace("\t", " ").replace("\n", " "), Long.class);

		if (!ObjectUtils.isEmpty(dto.vctnUserId())) {
			query.setParameter("vctnUserId", dto.vctnUserId());
			countQuery.setParameter("vctnUserId", dto.vctnUserId());
		}
		if (!ObjectUtils.isEmpty(dto.vctnSeCd())) {
			query.setParameter("vctnSeCd", dto.vctnSeCd());
			countQuery.setParameter("vctnSeCd", dto.vctnSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.vctnBgngYmd())) {
			query.setParameter("vctnBgngYmd", dto.vctnBgngYmd());
			countQuery.setParameter("vctnBgngYmd", dto.vctnBgngYmd());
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
			countQueryResult = customCntRepository.getVctnCnt(countQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<VctnResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<VctnResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 휴가 상세 조회
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public VctnResponse findVctn(VctnFindQuery dto) throws Exception {
		String queryStr = """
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
						AND cmmn_cd_id = (
							SELECT
								user_dept_se_cd
							FROM
								user_table
							WHERE
								use_yn = 'Y'
								AND user_id = :vctnUserId
						)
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
					vctn_user_id AS vctn_user_id,
					user_tbl.user_nm AS vctn_user_nm,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
							AND cmmn_cd_id = user_tbl.user_dept_se_cd
					) AS user_dept_se_nm,
					(
						SELECT
							user_whol_dept_nm
						FROM
							dept_hierarchy
						WHERE
							cmmn_cd_id = user_tbl.user_dept_se_cd
						ORDER BY
							LENGTH(user_whol_dept_nm) DESC
						LIMIT 1
					) AS user_whol_dept_nm,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0001'
							AND cmmn_cd_id = user_tbl.user_jbgd_se_cd
					) AS user_jbgd_se_nm,
					vctn_se_cd AS vctn_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
							AND cmmn_cd_id = vctn_tbl.vctn_se_cd
					) AS vctn_se_nm,
					vctn_bgng_ymd AS vctn_bgng_ymd,
					vctn_end_ymd AS vctn_end_ymd,
					vctn_use_cnt AS vctn_use_cnt,
					vctn_tbl.atrz_doc_no AS atrz_doc_no,
					atrz_tbl.drft_ymd AS drft_ymd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1001'
							AND cmmn_cd_id = atrz_tbl.atrz_stts_se_cd
					) AS atrz_stts_se_nm,
					vctn_tbl.use_yn AS use_yn,
					TO_CHAR(vctn_tbl.reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					vctn_tbl.rgtr_id AS rgtr_id,
					TO_CHAR(vctn_tbl.mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					vctn_tbl.mdfr_id AS mdfr_id
				FROM
					vctn_table vctn_tbl,
					user_table user_tbl,
					atrz_table atrz_tbl
				WHERE
					vctn_tbl.use_yn = 'Y'
					AND user_tbl.use_yn = 'Y'
					AND atrz_tbl.use_yn = 'Y'
					AND vctn_user_id = :vctnUserId
					AND vctn_se_cd = :vctnSeCd
					AND vctn_bgng_ymd = :vctnBgngYmd
					AND vctn_tbl.vctn_user_id = user_tbl.user_id
					AND vctn_tbl.atrz_doc_no = atrz_tbl.doc_no
				ORDER BY
					vctn_user_nm,
					vctn_se_cd,
					vctn_bgng_ymd DESC
				""";

		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("vctnUserId", dto.vctnUserId()).setParameter("vctnSeCd", dto.vctnSeCd())
				.setParameter("vctnBgngYmd", dto.vctnBgngYmd());

		List<Map> queryResultList = query.getResultList();
		Map queryResult = queryResultList.stream().findFirst().orElse(null);

		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<VctnResponse>() {
		});
	}

	/***
	 * 휴가 정보 목록 조회
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Page<VctnResponse> srchVctnInfo(VctnSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.vctnUserId()) ? "AND vctn_user_id = :vctnUserId \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.vctnBgngYmd()) ? "AND vctn_bgng_ymd LIKE '%' || :vctnBgngYmd || '%' \r\n"
						: "");

		String queryStr = """
				WITH vctn_list AS (
					SELECT
						vctn_user_id,
						vctn_se_cd,
						COALESCE((
							SELECT
								cmmn_cd_id
							FROM
								cmmn_cd_table
							WHERE
								use_yn = 'Y'
								AND (cmmn_cd_clsf_id, cmmn_cd_id) = (
									SELECT
										cmmn_cd_up_clsf_id,
										cmmn_cd_up_id
									FROM
										cmmn_cd_table
									WHERE
										use_yn = 'Y'
										AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
										AND cmmn_cd_id = vctn_tbl.vctn_se_cd
									)
						), vctn_tbl.vctn_se_cd) AS vctn_se_up_cd,
						SUM(CASE
								WHEN atrz_doc_no IS NULL OR TRIM(atrz_doc_no) = ''
								THEN vctn_use_cnt
								WHEN atrz_doc_no IS NOT NULL AND TRIM(atrz_doc_no) != ''
									AND (
										SELECT
											atrz_stts_se_cd
										FROM
											atrz_table
										WHERE
											use_yn = 'Y'
											AND doc_no = atrz_doc_no
										) = '00020' /*** (CD) 결재 */
								THEN vctn_use_cnt
								ELSE 0
							END
						) AS vctn_use_cnt,
						(
							SELECT
								cmmn_cd_user_dfn_vl1
							FROM
								cmmn_cd_table
							WHERE
								use_yn = 'Y'
								AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
								AND cmmn_cd_id = vctn_tbl.vctn_se_cd
						) AS is_count /*** 잔여 합계 제외 */
					FROM
						vctn_table vctn_tbl
					WHERE
						use_yn = 'Y'
					""" + whereQuery.toString() + """
					GROUP BY
						vctn_user_id,
						vctn_se_cd
				)
				SELECT
					vctn_user_id AS vctn_user_id,
					(
						SELECT
							user_nm
						FROM
							user_table
						WHERE
							user_table.use_yn = 'Y'
							AND user_id = vctn_user_id
					) AS vctn_user_nm,
					cmmn_cd_id AS vctn_se_cd,
					cmmn_cd_nm AS vctn_se_nm,
					COALESCE(vctn_use_cnt, 0) AS vctn_use_cnt
				FROM (
					SELECT
						cmmn_cd_id,
						cmmn_cd_nm
					FROM
						cmmn_cd_table
					WHERE
						use_yn = 'Y'
						AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
				) base
				LEFT JOIN (
					SELECT
						vctn_user_id,
						vctn_se_cd,
						vctn_use_cnt
					FROM
						vctn_list
					UNION
					SELECT
						vctn_user_id,
						vctn_se_up_cd,
						SUM(vctn_use_cnt) AS vctn_use_cnt
					FROM
						vctn_list
					WHERE
						vctn_se_up_cd != '00010' /*** 휴가 */
					GROUP BY
						vctn_user_id,
						vctn_se_up_cd
					UNION
					SELECT
						vctn_user_id,
						'00010' AS vctn_se_up_cd, /*** 휴가 */
						SUM(vctn_use_cnt) AS vctn_use_cnt
					FROM
						vctn_list
					WHERE
						is_count = '1'
						AND vctn_se_cd != '00000' /*** 지급 */
					GROUP BY
						vctn_user_id
					UNION
					SELECT
						vctn_user_id,
						'00002', /*** 잔여 */
						SUM(vctn_use_cnt) AS vctn_use_cnt
					FROM
						vctn_list
					WHERE
						is_count = '1'
					GROUP BY
						vctn_user_id
				) vctn_tbl
				ON
					base.cmmn_cd_id = vctn_tbl.vctn_se_cd
				ORDER BY
					vctn_user_id,
					cmmn_cd_id
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		String countQueryStr = """
				WITH vctn_list AS (
				SELECT
					vctn_user_id,
					vctn_se_cd,
					COALESCE((
						SELECT
							cmmn_cd_id
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND (cmmn_cd_clsf_id, cmmn_cd_id) = (
								SELECT
									cmmn_cd_up_clsf_id,
									cmmn_cd_up_id
								FROM
									cmmn_cd_table
								WHERE
									use_yn = 'Y'
									AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
									AND cmmn_cd_id = vctn_tbl.vctn_se_cd
								)
					), vctn_tbl.vctn_se_cd) AS vctn_se_up_cd,
					SUM(CASE
							WHEN atrz_doc_no IS NULL OR TRIM(atrz_doc_no) = ''
							THEN vctn_use_cnt
							WHEN atrz_doc_no IS NOT NULL AND TRIM(atrz_doc_no) != ''
								AND (
									SELECT
										atrz_stts_se_cd
									FROM
										atrz_table
									WHERE
										use_yn = 'Y'
										AND doc_no = atrz_doc_no
									) = '00020' /*** (CD) 결재 */
							THEN vctn_use_cnt
							ELSE 0
						END
					) AS vctn_use_cnt,
					(
						SELECT
							cmmn_cd_user_dfn_vl1
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
							AND cmmn_cd_id = vctn_tbl.vctn_se_cd
					) AS is_count /*** 잔여 합계 제외 */
				FROM
					vctn_table vctn_tbl
				WHERE
					use_yn = 'Y'
				""" + whereQuery.toString() + """
					GROUP BY
						vctn_user_id,
						vctn_se_cd
				)
				SELECT
					COUNT(1)
				FROM (
					SELECT
						vctn_user_id AS vctn_user_id,
						cmmn_cd_id AS vctn_se_cd
					FROM (
						SELECT
							cmmn_cd_id,
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_1020'
					) base
					LEFT JOIN (
						SELECT
							vctn_user_id,
							vctn_se_cd,
							vctn_use_cnt
						FROM
							vctn_list
						UNION
						SELECT
							vctn_user_id,
							vctn_se_up_cd,
							SUM(vctn_use_cnt) AS vctn_use_cnt
						FROM
							vctn_list
						WHERE
							vctn_se_up_cd != '00010' /*** 휴가 */
						GROUP BY
							vctn_user_id,
							vctn_se_up_cd
						UNION
						SELECT
							vctn_user_id,
							'00010' AS vctn_se_up_cd, /*** 휴가 */
							SUM(vctn_use_cnt) AS vctn_use_cnt
						FROM
							vctn_list
						WHERE
							is_count = '1'
							AND vctn_se_cd != '00000' /*** 지급 */
						GROUP BY
							vctn_user_id
						UNION
						SELECT
							vctn_user_id,
							'00002', /*** 잔여 */
							SUM(vctn_use_cnt) AS vctn_use_cnt
						FROM
							vctn_list
						WHERE
							is_count = '1'
						GROUP BY
							vctn_user_id
					) vctn_tbl
					ON
						base.cmmn_cd_id = vctn_tbl.vctn_se_cd
				)
				""";
		Query countQuery = entityManager
				.createNativeQuery(countQueryStr.stripIndent().replace("\t", " ").replace("\n", " "), Long.class);

		if (!ObjectUtils.isEmpty(dto.vctnUserId())) {
			query.setParameter("vctnUserId", dto.vctnUserId());
			countQuery.setParameter("vctnUserId", dto.vctnUserId());
		}
		if (!ObjectUtils.isEmpty(dto.vctnBgngYmd())) {
			query.setParameter("vctnBgngYmd", dto.vctnBgngYmd());
			countQuery.setParameter("vctnBgngYmd", dto.vctnBgngYmd());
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
			countQueryResult = customCntRepository.getVctnInfoCnt(countQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<VctnResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<VctnResponse>>() {
				}), pageable, countQueryResult);
	}
}