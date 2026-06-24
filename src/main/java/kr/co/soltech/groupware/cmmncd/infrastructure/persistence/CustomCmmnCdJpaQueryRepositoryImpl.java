package kr.co.soltech.groupware.cmmncd.infrastructure.persistence;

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
import jakarta.persistence.TypedQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomCmmnCdJpaQueryRepositoryImpl implements CustomCmmnCdJpaQueryRepository {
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
	 * 공통코드 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<CmmnCdResponse> srchCmmnCd(CmmnCdSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.cmmnCdClsfId()) ? " AND id.cmmnCdClsfId = :cmmnCdClsfId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.cmmnCdId()) ? " AND id.cmmnCdId = :cmmnCdId \r\n" : "");
		whereQuery
				.append(!ObjectUtils.isEmpty(dto.cmmnCdNm()) ? " AND cmmnCdNm LIKE '%' || :cmmnCdNm || '%' \r\n" : "");

		String queryStr = """
				SELECT
					id.cmmnCdClsfId AS cmmn_cd_clsf_id,
					(
						SELECT
							cmmnCdClsfNm
						FROM
							CMMN_CD_CLSF_TABLE
						WHERE
							useYn = 'Y'
							AND cmmnCdClsfId = cmmn_cd_tbl.id.cmmnCdClsfId
					) AS cmmn_cd_clsf_nm,
					id.cmmnCdId AS cmmn_cd_id,
					cmmnCdNm AS cmmn_cd_nm,
					cmmnCdExpln AS cmmn_cd_expln,
					cmmnCdUserDfnVl1 AS cmmn_cd_user_dfn_vl1,
					cmmnCdUserDfnVl2 AS cmmn_cd_user_dfn_vl2,
					cmmnCdUserDfnVl3 AS cmmn_cd_user_dfn_vl3,
					cmmnCdSortNo AS cmmn_cd_sort_no,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					CMMN_CD_TABLE cmmn_cd_tbl
				WHERE
					useYn = 'Y'""" + whereQuery.toString() + """
				ORDER BY
					cmmn_cd_clsf_id,
					cmmn_cd_sort_no
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					CMMN_CD_TABLE cmmn_cd_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.cmmnCdClsfId())) {
			typedQuery.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId());
			countTypedQuery.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId());
		}
		if (!ObjectUtils.isEmpty(dto.cmmnCdId())) {
			typedQuery.setParameter("cmmnCdId", dto.cmmnCdId());
			countTypedQuery.setParameter("cmmnCdId", dto.cmmnCdId());
		}
		if (!ObjectUtils.isEmpty(dto.cmmnCdNm())) {
			typedQuery.setParameter("cmmnCdNm", dto.cmmnCdNm());
			countTypedQuery.setParameter("cmmnCdNm", dto.cmmnCdNm());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			typedQuery.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			typedQuery.setMaxResults(pageable.getPageSize());
		}

		List<Map> queryResult = typedQuery.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getCmmnCdCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<CmmnCdResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<CmmnCdResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 공통코드 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public CmmnCdResponse findCmmnCd(CmmnCdFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					id.cmmnCdClsfId AS cmmn_cd_clsf_id,
					(
						SELECT
							cmmnCdClsfNm
						FROM
							CMMN_CD_CLSF_TABLE
						WHERE
							useYn = 'Y'
							AND cmmnCdClsfId = cmmn_cd_tbl.id.cmmnCdClsfId
					) AS cmmn_cd_clsf_nm,
					id.cmmnCdId AS cmmn_cd_id,
					cmmnCdNm AS cmmn_cd_nm,
					cmmnCdExpln AS cmmn_cd_expln,
					cmmnCdUserDfnVl1 AS cmmn_cd_user_dfn_vl1,
					cmmnCdUserDfnVl2 AS cmmn_cd_user_dfn_vl2,
					cmmnCdUserDfnVl3 AS cmmn_cd_user_dfn_vl3,
					cmmnCdSortNo AS cmmn_cd_sort_no,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					CMMN_CD_TABLE cmmn_cd_tbl
				WHERE
					useYn = 'Y'
					AND id.cmmnCdClsfId = :cmmnCdClsfId
					AND id.cmmnCdId = :cmmnCdId
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId()).setParameter("cmmnCdId", dto.cmmnCdId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<CmmnCdResponse>() {
		});
	}

	/***
	 * 사용자용 공통코드 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public List<CmmnCdResponse> srchUserCmmnCd(String cmmnCdClsfUserDfnVl1) throws Exception {
		String queryStr = """
				SELECT
					(
						SELECT
							cmmnCdClsfNm
						FROM
							CMMN_CD_CLSF_TABLE
						WHERE
							useYn = 'Y'
							AND cmmnCdClsfId = cmmn_cd_tbl.id.cmmnCdClsfId
					) AS cmmn_cd_clsf_nm,
					id.cmmnCdId AS cmmn_cd_id,
					cmmnCdNm AS cmmn_cd_nm,
					cmmnCdExpln AS cmmn_cd_expln,
					cmmnCdUserDfnVl1 AS cmmn_cd_user_dfn_vl1,
					cmmnCdUserDfnVl2 AS cmmn_cd_user_dfn_vl2,
					cmmnCdUserDfnVl3 AS cmmn_cd_user_dfn_vl3,
					cmmnCdSortNo AS cmmn_cd_sort_no
				FROM
					CMMN_CD_TABLE cmmn_cd_tbl
				WHERE
					useYn = 'Y'
					AND cmmnCdClsfId IN (
						SELECT
							cmmnCdClsfId
						FROM
							CMMN_CD_CLSF_TABLE
						WHERE
							cmmnCdClsfUserDfnVl1 = :cmmnCdClsfUserDfnVl1
					)
				ORDER BY
					cmmn_cd_sort_no
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		typedQuery.setParameter("cmmnCdClsfUserDfnVl1", cmmnCdClsfUserDfnVl1);

		List<Map> queryResult = typedQuery.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<List<CmmnCdResponse>>() {
		});
	}

	/***
	 * 조직도용 공통코드(부서) 목록 조회
	 */
	@SuppressWarnings({ "unchecked" })
	@Override
	public List<Map<String, Object>> srchOgnzChrtDept(CmmnCdSrchQuery dto) throws Exception {
		String queryStr = """
				WITH RECURSIVE dept_list AS (
					SELECT
						cmmn_cd_id,
						cmmn_cd_nm,
						cmmn_cd_up_id,
						cmmn_cd_up_clsf_id,
						1 AS dpth
					FROM
						cmmn_cd_table
					WHERE
						use_yn = 'Y'
						AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
						AND cmmn_cd_id = '000000'
					UNION ALL
					SELECT
						cmmn_cd_tbl.cmmn_cd_id,
						cmmn_cd_tbl.cmmn_cd_nm,
						cmmn_cd_tbl.cmmn_cd_up_id,
						cmmn_cd_tbl.cmmn_cd_up_clsf_id,
						depts.dpth + 1 as dpth
					FROM (
						SELECT
							cmmn_cd_id,
							cmmn_cd_nm,
							cmmn_cd_up_id,
							cmmn_cd_up_clsf_id
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0000'
					) cmmn_cd_tbl
					INNER JOIN
						dept_list depts
					ON
						cmmn_cd_tbl.cmmn_cd_up_id = depts.cmmn_cd_id
					)
					SELECT
						cmmn_cd_id AS dept_cd,
						cmmn_cd_nm AS dept_nm,
						cmmn_cd_up_id AS dept_up_cd,
						1 AS dpth
					FROM
						dept_list
					ORDER BY
						dpth,
						dept_up_cd
				""";
		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "),
				Map.class);

		return query.getResultList();
	}

	/***
	 * 도메인별 파일 업로드 확장자 허용 상세 조회
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public CmmnCdResponse srchSupportExtn(CmmnCdSrchQuery dto) throws Exception {
		String queryStr = """
				SELECT
					cmmn_cd_id,
					cmmn_cd_nm,
					cmmn_cd_user_dfn_vl1,
					cmmn_cd_user_dfn_vl2,
					cmmn_cd_user_dfn_vl3,
					use_yn AS use_yn,
					TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtr_id AS rgtr_id,
					TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfr_id AS mdfr_id
				FROM
					cmmn_cd_table
				WHERE
					use_yn = 'Y'
					AND cmmn_cd_clsf_id = '[ORG_CODE]_9000'
					AND cmmn_cd_id = :cmmnCdId
					""";
		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("cmmnCdId", dto.cmmnCdId());

		List<Map> queryResultList = query.getResultList();
		Map queryResult = queryResultList.stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<CmmnCdResponse>() {
		});
	}

	/***
	 * 결재, 근태, 휴가, 일정 구분코드 맵핑 목록 조회
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Map<String, Object> srchAtrzMapping(CmmnCdSrchQuery dto) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		if (!ObjectUtils.isEmpty(dto.cmmnCdUserDfnVl1())) {
			whereQuery.append(" AND tbl_1010.cmmn_cd_id_1010 = :cmmnCdUserDfnVl1 \r\n");
		} else if (!ObjectUtils.isEmpty(dto.cmmnCdUserDfnVl2())) {
			whereQuery.append(" AND tbl_1020.cmmn_cd_id_1020 = :cmmnCdUserDfnVl2 \r\n");
		}

		String queryStr = """
				SELECT
					cmmn_cd_id_1000 AS doc_se_cd,
					cmmn_cd_nm_1000 AS doc_se_nm,
					tbl_1010.cmmn_cd_id_1010 AS atdc_se_cd,
					cmmn_cd_nm_1010 AS atdc_se_nm,
					tbl_1020.cmmn_cd_id_1020 AS vctn_se_cd,
					cmmn_cd_nm_1020 AS vctn_se_nm,
					tbl_1030.cmmn_cd_id_1030 AS schdl_se_cd,
					cmmn_cd_nm_1030 AS schdl_se_nm
				FROM (
					SELECT
						cmmn_cd_id AS cmmn_cd_id_1000,
						cmmn_cd_nm AS cmmn_cd_nm_1000,
						UNNEST(STRING_TO_ARRAY(cmmn_cd_user_dfn_vl1, ',')) AS cmmn_cd_id_1010
					FROM
						cmmn_cd_table
					WHERE
						cmmn_cd_clsf_id = '[ORG_CODE]_1000'
				) tbl_1000
				LEFT OUTER JOIN (
					SELECT
						cmmn_cd_id AS cmmn_cd_id_1010,
						cmmn_cd_nm AS cmmn_cd_nm_1010,
						(STRING_TO_ARRAY(cmmn_cd_user_dfn_vl2, ','))[1] AS cmmn_cd_id_1020,
						(STRING_TO_ARRAY(cmmn_cd_user_dfn_vl2, ','))[2] AS cmmn_cd_id_1030
					FROM
						cmmn_cd_table
					WHERE
						cmmn_cd_clsf_id = '[ORG_CODE]_1010'
				) tbl_1010
				ON
					tbl_1000.cmmn_cd_id_1010 = tbl_1010.cmmn_cd_id_1010
				LEFT OUTER JOIN (
					SELECT
						cmmn_cd_id AS cmmn_cd_id_1020,
						cmmn_cd_nm AS cmmn_cd_nm_1020
					FROM
						cmmn_cd_table
					WHERE
						cmmn_cd_clsf_id = '[ORG_CODE]_1020'
				) tbl_1020
				ON
					tbl_1010.cmmn_cd_id_1020 = tbl_1020.cmmn_cd_id_1020
				LEFT OUTER JOIN (
					SELECT
						cmmn_cd_id AS cmmn_cd_id_1030,
						cmmn_cd_nm AS cmmn_cd_nm_1030
					FROM
						cmmn_cd_table
					WHERE
						cmmn_cd_clsf_id = '[ORG_CODE]_1030'
				) tbl_1030
				ON
					tbl_1010.cmmn_cd_id_1030 = tbl_1030.cmmn_cd_id_1030
				WHERE
					cmmn_cd_id_1000 = :cmmnCdId
					""" + whereQuery.toString() + """
				ORDER BY
					cmmn_cd_id_1000,
					tbl_1010.cmmn_cd_id_1010,
					tbl_1020.cmmn_cd_id_1020,
					tbl_1030.cmmn_cd_id_1030
				""";

		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("cmmnCdId", dto.cmmnCdId());
		if (!ObjectUtils.isEmpty(dto.cmmnCdUserDfnVl1())) {
			query.setParameter("cmmnCdUserDfnVl1", dto.cmmnCdUserDfnVl1());
		} else if (!ObjectUtils.isEmpty(dto.cmmnCdUserDfnVl2())) {
			query.setParameter("cmmnCdUserDfnVl2", dto.cmmnCdUserDfnVl2());
		}
		List<Map> queryResultList = query.getResultList();

		return queryResultList.stream().findFirst().orElse(null);
	}
}