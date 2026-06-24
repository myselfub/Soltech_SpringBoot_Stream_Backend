package kr.co.soltech.groupware.user.infrastructure.persistence;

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
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserResponse;
import lombok.RequiredArgsConstructor;

/***
 * 사용자 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomUserJpaQueryRepositoryImpl implements CustomUserJpaQueryRepository {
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
	 * 사용자 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<UserResponse> srchUser(UserSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.userId()) ? "AND userId LIKE '%' || :userId || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.userEmpNo()) ? "AND userEmpNo LIKE '%' || :userEmpNo || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.userNm()) ? "AND userNm LIKE '%' || :userNm || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.userBrthYmd()) ? "AND userBrthYmd LIKE '%' || :userBrthYmd || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.userJncmpYmd()) ? "AND userJncmpYmd LIKE '%' || :userJncmpYmd || '%' \r\n"
						: "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.userDeptSeCd()) ? "AND userDeptSeCd = :userDeptSeCd \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.userJbgdSeCd()) ? "AND userJbgdSeCd = :userJbgdSeCd \r\n" : "");
		whereQuery
				.append(!ObjectUtils.isEmpty(dto.userAuthrtSeCd()) ? "AND userAuthrtSeCd = :userAuthrtSeCd \r\n" : "");

		String queryStr = """
				SELECT
					userId AS user_id,
					userEmpNo AS user_emp_no,
					userNm AS user_nm,
					userHpNo AS user_hp_no,
					userEml AS user_eml,
					userAddr AS user_addr,
					userBrthYmd AS user_brth_ymd,
					userJncmpYmd AS user_jncmp_ymd,
					userAtdcId AS user_atdc_id,
					userDeptSeCd AS user_dept_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0000'
							AND id.cmmnCdId = user_tbl.userDeptSeCd
					) AS user_dept_se_nm,
					userJbgdSeCd AS user_jbgd_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0001'
							AND id.cmmnCdId = user_tbl.userJbgdSeCd
					) AS user_jbgd_se_nm,
					userAuthrtSeCd AS user_authrt_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_0002'
							AND id.cmmnCdId = user_tbl.userAuthrtSeCd
					) AS user_authrt_se_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					USER_TABLE user_tbl
				WHERE
					useYn = 'Y'""" + whereQuery.toString() + """
				ORDER BY
					user_emp_no
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					USER_TABLE user_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.userId())) {
			typedQuery.setParameter("userId", dto.userId());
			countTypedQuery.setParameter("userId", dto.userId());
		}
		if (!ObjectUtils.isEmpty(dto.userEmpNo())) {
			typedQuery.setParameter("userEmpNo", dto.userEmpNo());
			countTypedQuery.setParameter("userEmpNo", dto.userEmpNo());
		}
		if (!ObjectUtils.isEmpty(dto.userNm())) {
			typedQuery.setParameter("userNm", dto.userNm());
			countTypedQuery.setParameter("userNm", dto.userNm());
		}
		if (!ObjectUtils.isEmpty(dto.userBrthYmd())) {
			typedQuery.setParameter("userBrthYmd", dto.userBrthYmd());
			countTypedQuery.setParameter("userBrthYmd", dto.userBrthYmd());
		}
		if (!ObjectUtils.isEmpty(dto.userJncmpYmd())) {
			typedQuery.setParameter("userJncmpYmd", dto.userJncmpYmd());
			countTypedQuery.setParameter("userJncmpYmd", dto.userJncmpYmd());
		}
		if (!ObjectUtils.isEmpty(dto.userDeptSeCd())) {
			typedQuery.setParameter("userDeptSeCd", dto.userDeptSeCd());
			countTypedQuery.setParameter("userDeptSeCd", dto.userDeptSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.userJbgdSeCd())) {
			typedQuery.setParameter("userJbgdSeCd", dto.userJbgdSeCd());
			countTypedQuery.setParameter("userJbgdSeCd", dto.userJbgdSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.userAuthrtSeCd())) {
			typedQuery.setParameter("userAuthrtSeCd", dto.userAuthrtSeCd());
			countTypedQuery.setParameter("userAuthrtSeCd", dto.userAuthrtSeCd());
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
			countQueryResult = customCntRepository.getUserCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<UserResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<UserResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 사용자 상세 조회
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public UserResponse findUser(UserFindQuery dto) throws Exception {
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
								AND user_id = :userId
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
					user_id AS user_id,
					user_emp_no AS user_emp_no,
					user_nm AS user_nm,
					user_hp_no AS user_hp_no,
					user_eml AS user_eml,
					user_addr AS user_addr,
					user_brth_ymd AS user_brth_ymd,
					user_jncmp_ymd AS user_jncmp_ymd,
					user_atdc_id AS user_atdc_id,
					user_dept_se_cd AS user_dept_se_cd,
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
						ORDER BY
							LENGTH(user_whol_dept_nm) DESC
						LIMIT 1
					) AS user_whol_dept_nm,
					user_jbgd_se_cd AS user_jbgd_se_cd,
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
					user_authrt_se_cd AS user_authrt_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0002'
							AND cmmn_cd_id = user_tbl.user_authrt_se_cd
					) AS user_authrt_se_nm,
					use_yn AS use_yn,
					TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtr_id AS rgtr_id,
					TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfr_id AS mdfr_id
				FROM
					user_table user_tbl
				WHERE
					use_yn = 'Y'
					AND user_id = :userId
				""";

		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("userId", dto.userId());

		List<Map> queryResultList = query.getResultList();
		Map queryResult = queryResultList.stream().findFirst().orElse(null);

		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<UserResponse>() {
		});
	}

	/***
	 * 사용자 로그인
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public UserLoginResponse loginUser(UserFindQuery dto) throws Exception {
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
								AND user_id = :userId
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
					user_id AS user_id,
					user_pw AS user_pw,
					user_emp_no AS user_emp_no,
					user_nm AS user_nm,
					user_dept_se_cd AS user_dept_se_cd,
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
						ORDER BY
							LENGTH(user_whol_dept_nm) DESC
						LIMIT 1
					) AS user_whol_dept_nm,
					user_jbgd_se_cd AS user_jbgd_se_cd,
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
					user_authrt_se_cd AS user_authrt_se_cd,
					(
						SELECT
							cmmn_cd_nm
						FROM
							cmmn_cd_table
						WHERE
							use_yn = 'Y'
							AND cmmn_cd_clsf_id = '[ORG_CODE]_0002'
							AND cmmn_cd_id = user_tbl.user_authrt_se_cd
					) AS user_authrt_se_nm,
					use_yn AS use_yn,
					TO_CHAR(reg_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtr_id AS rgtr_id,
					TO_CHAR(mdfcn_dt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfr_id AS mdfr_id
				FROM
					user_table user_tbl
				WHERE
					use_yn = 'Y'
					AND user_id = :userId
				""";

		Query query = entityManager
				.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("userId", dto.userId());

		List<Map> queryResultList = query.getResultList();
		Map queryResult = queryResultList.stream().findFirst().orElse(null);

		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<UserLoginResponse>() {
		});
	}

	/***
	 * 사용자 존재 유무 확인
	 */
	@Override
	public boolean existsById(UserFindQuery dto) throws Exception {
		String queryStr = """
					SELECT
						COUNT(userId) AS userId
					FROM
						USER_TABLE user_tbl
					WHERE
						userId = :userId
				""";
		return entityManager.createQuery(queryStr, Boolean.class).setParameter("userId", dto.userId())
				.getSingleResult();
	}
}