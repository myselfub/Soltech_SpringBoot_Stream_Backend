package kr.co.soltech.groupware.authrt.infrastructure.persistence;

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
import jakarta.persistence.TypedQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 권한 커스텀 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAuthrtJpaQueryRepositoryImpl implements CustomAuthrtJpaQueryRepository {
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
	 * 권한 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<AuthrtResponse> srchAuthrt(AuthrtSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.authrtSeCd()) ? "AND id.authrtSeCd = :authrtSeCd \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuId()) ? "AND id.menuId LIKE '%' || :menuId || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.authrtBgngYmd()) ? "AND authrtBgngYmd LIKE '%' || :authrtBgngYmd || '%' \r\n"
						: "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.authrtEndYmd()) ? "AND authrtEndYmd LIKE '%' || :authrtEndYmd || '%' \r\n"
						: "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.mthdList()) ? "AND mthdList LIKE '%' || :mthdList || '%' \r\n" : "");

		String queryStr = """
				SELECT
					id.authrtSeCd AS authrt_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0002'
							AND id.cmmnCdId = authrt_tbl.id.authrtSeCd
					) AS authrt_se_nm,
					id.menuId AS menu_id,
					authrtBgngYmd AS authrt_bgng_ymd,
					authrtEndYmd AS authrt_end_ymd,
					mthdList AS mthd_list,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					AUTHRT_TABLE authrt_tbl
				WHERE
					useYn = 'Y'""" + whereQuery.toString() + """
				ORDER BY
					authrt_se_cd,
					menu_id
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					AUTHRT_TABLE authrt_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.authrtSeCd())) {
			typedQuery.setParameter("authrtSeCd", dto.authrtSeCd());
			countTypedQuery.setParameter("authrtSeCd", dto.authrtSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.menuId())) {
			typedQuery.setParameter("menuId", dto.menuId());
			countTypedQuery.setParameter("menuId", dto.menuId());
		}
		if (!ObjectUtils.isEmpty(dto.authrtBgngYmd())) {
			typedQuery.setParameter("authrtBgngYmd", dto.authrtBgngYmd());
			countTypedQuery.setParameter("authrtBgngYmd", dto.authrtBgngYmd());
		}
		if (!ObjectUtils.isEmpty(dto.authrtEndYmd())) {
			typedQuery.setParameter("authrtEndYmd", dto.authrtEndYmd());
			countTypedQuery.setParameter("authrtEndYmd", dto.authrtEndYmd());
		}
		if (!ObjectUtils.isEmpty(dto.mthdList())) {
			typedQuery.setParameter("mthdList", dto.mthdList());
			countTypedQuery.setParameter("mthdList", dto.mthdList());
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
			countQueryResult = customCntRepository.getAuthrtCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AuthrtResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AuthrtResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 권한 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public AuthrtResponse findAuthrt(AuthrtFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					id.authrtSeCd AS authrt_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0002'
							AND id.cmmnCdId = authrt_tbl.id.authrtSeCd
					) AS authrt_se_nm,
					id.menuId AS menu_id,
					authrtBgngYmd AS authrt_bgng_ymd,
					authrtEndYmd AS authrt_end_ymd,
					mthdList AS mthd_list,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					AUTHRT_TABLE authrt_tbl
				WHERE
					useYn = 'Y'
					AND id.authrtSeCd = :authrtSeCd
					AND id.menuId = :menuId
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("authrtSeCd", dto.authrtSeCd()).setParameter("menuId", dto.menuId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<AuthrtResponse>() {
		});
	}

	/***
	 * 권한별 메뉴 목록 조회
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> srchUrlAuth() throws Exception {
		String queryStr = """
				SELECT
					menu_tbl.menu_id AS menu_id,
					menu_tbl.menu_url AS menu_url,
					menu_tbl.menu_bgng_ymd AS menu_bgng_ymd,
					menu_tbl.menu_end_ymd AS menu_end_ymd,
					authrt_tbl.authrt_se_cd AS authrt_se_cd,
					authrt_tbl.authrt_end_ymd AS authrt_end_ymd,
					authrt_tbl.authrt_bgng_ymd AS authrt_bgng_ymd,
					cmmn_tbl.cmmn_cd_nm AS authrt_se_nm
				FROM (
					SELECT
						menuId AS menu_id,
						menuUrl AS menu_url,
						menuBgngYmd AS menu_bgng_ymd,
						menuEndYmd AS menu_end_ymd
					FROM
						MENU_TABLE
					WHERE
						useYn = 'Y'
						AND current_date BETWEEN TO_DATE(menuBgngYmd, 'yyyyMMdd') AND TO_DATE(menuEndYmd, 'yyyyMMdd')
				) menu_tbl, (
					SELECT
						id.authrtSeCd AS authrt_se_cd,
						authrtBgngYmd AS authrt_bgng_ymd,
						authrtEndYmd AS authrt_end_ymd,
						id.menuId AS menu_id
					FROM
						AUTHRT_TABLE
					WHERE
						useYn = 'Y'
						AND current_date BETWEEN TO_DATE(authrtBgngYmd, 'yyyyMMdd') AND TO_DATE(authrtEndYmd, 'yyyyMMdd')
				) authrt_tbl, (
					SELECT
						id.cmmnCdId AS cmmn_cd_id,
						cmmnCdNm AS cmmn_cd_nm,
						cmmnCdExpln AS cmmn_cd_expln
					FROM
						CMMN_CD_TABLE
					WHERE
						useYn = 'Y'
						AND id.cmmnCdClsfId = '[ORG_CODE]_0002'
				) cmmn_tbl
				WHERE
					menu_tbl.menu_id = authrt_tbl.menu_id
					AND authrt_tbl.authrt_se_cd = cmmn_tbl.cmmn_cd_id
				ORDER BY
					menu_tbl.menu_id
				""";

		return entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.getResultStream().map(map -> (Map<String, Object>) map).toList();
	}

	/***
	 * 사용자 권한 조회
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Map<String, String> findUserAuthrt(String userId, String menuUrl, String menuMethod) throws Exception {
		String queryStr = """
				SELECT
					join_tbl.user_id AS user_id,
					join_tbl.authrt_se_cd AS authrt_se_cd,
					join_tbl.authrt_se_nm AS authrt_se_nm,
					join_tbl.authrt_end_ymd AS authrt_end_ymd,
					join_tbl.authrt_bgng_ymd AS authrt_bgng_ymd,
					join_tbl.mthd_list AS mthd_list,
					menu_tbl.menu_id AS menu_id,
					menu_tbl.menu_url AS menu_url,
					menu_tbl.menu_bgng_ymd AS menu_bgng_ymd,
					menu_tbl.menu_end_ymd AS menu_end_ymd
				FROM (
					SELECT
						user_tbl.user_id AS user_id,
						user_tbl.user_authrt_se_cd AS authrt_se_cd,
						cmmn_tbl.cmmn_cd_nm AS authrt_se_nm,
						authrt_tbl.authrt_end_ymd AS authrt_end_ymd,
						authrt_tbl.authrt_bgng_ymd AS authrt_bgng_ymd,
						authrt_tbl.menu_id AS menu_id,
						authrt_tbl.mthd_list AS mthd_list
					FROM (
						SELECT
							userId AS user_id,
							userAuthrtSeCd AS user_authrt_se_cd
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = :userId
					) user_tbl, (
						SELECT
							id.cmmnCdId AS cmmn_cd_id,
							cmmnCdNm AS cmmn_cd_nm,
							cmmnCdExpln AS cmmn_cd_expln
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0002'
					) cmmn_tbl, (
						SELECT
							id.authrtSeCd AS authrt_se_cd,
							authrtBgngYmd AS authrt_bgng_ymd,
							authrtEndYmd AS authrt_end_ymd,
							mthdList AS mthd_list,
							id.menuId AS menu_id
						FROM
							AUTHRT_TABLE
						WHERE
							useYn = 'Y'
							AND mthdList LIKE '%' || :menuMethod || '%'
							AND current_date BETWEEN TO_DATE(authrtBgngYmd, 'yyyyMMdd') AND TO_DATE(authrtEndYmd, 'yyyyMMdd')
					) authrt_tbl
					WHERE
						user_tbl.user_authrt_se_cd = cmmn_tbl.cmmn_cd_id
						AND (
							user_tbl.user_authrt_se_cd = authrt_tbl.authrt_se_cd
							OR authrt_tbl.authrt_se_cd = '00000' /*** 누구나 */
						)
				) join_tbl
				LEFT JOIN (
					SELECT
						menuId AS menu_id,
						menuUrl AS menu_url,
						menuBgngYmd AS menu_bgng_ymd,
						menuEndYmd AS menu_end_ymd
					FROM
						MENU_TABLE
					WHERE
						useYn = 'Y'
						AND current_date BETWEEN TO_DATE(menuBgngYmd, 'yyyyMMdd') AND TO_DATE(menuEndYmd, 'yyyyMMdd')
						AND :menuUrl LIKE menuUrl
				) menu_tbl
				ON
					join_tbl.menu_id = menu_tbl.menu_id
				WHERE
					menu_tbl.menu_id IS NOT NULL
				""";

		return entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("userId", userId).setParameter("menuUrl", menuUrl).setParameter("menuMethod", menuMethod)
				.getResultList().stream().findFirst().orElse(null);
	}
}