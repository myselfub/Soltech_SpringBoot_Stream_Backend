package kr.co.soltech.groupware.schdl.infrastructure.persistence;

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
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlResponse;
import lombok.RequiredArgsConstructor;

/***
 * 일정 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomSchdlJpaQueryRepositoryImpl implements CustomSchdlJpaQueryRepository {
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
	 * 일정 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<SchdlResponse> srchSchdl(SchdlSrchQuery dto, Pageable pageable) throws Exception {
		System.out.println(dto);
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlUserId()) ? "AND schdlUserId = :schdlUserId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlSeCd()) ? "AND schdlSeCd = :schdlSeCd \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlTtl()) ? "AND schdlTtl LIKE '%' || :schdlTtl || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlCn()) ? "AND schdlCn LIKE '%' || :schdlCn || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlBgngDt())
				? "AND TO_CHAR(schdlBgngDt, 'YYYYMMDD HH24MISS') LIKE '%' || :schdlBgngDt || '%' \r\n"
				: "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.schdlRlsYn()) ? "AND schdlRlsYn = :schdlRlsYn \r\n" : "");

		String queryStr = """
				SELECT
					schdlId AS schdl_id,
					schdlUserId AS schdl_user_id,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = schdl_tbl.schdlUserId
					) AS schdl_user_nm,
					schdlSeCd AS schdl_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1030'
							AND id.cmmnCdId = schdl_tbl.schdlSeCd
					) AS schdl_se_nm,
					schdlTtl AS schdl_ttl,
					schdlCn AS schdl_cn,
					TO_CHAR(schdlBgngDt, 'YYYY-MM-DD HH24:MI:SS') AS schdl_bgng_dt,
					TO_CHAR(schdlEndDt, 'YYYY-MM-DD HH24:MI:SS') AS schdl_end_dt,
					schdlRlsYn AS schdl_rls_yn,
					useYn AS use_yn,
					TO_CHAR(regDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtrId AS rgtr_id,
					TO_CHAR(mdfcnDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					SCHDL_TABLE schdl_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					schdl_user_nm,
					schdl_se_cd,
					schdl_bgng_dt DESC
				""";
		System.out.println(queryStr);

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					SCHDL_TABLE schdl_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.schdlUserId())) {
			typedQuery.setParameter("schdlUserId", dto.schdlUserId());
			countTypedQuery.setParameter("schdlUserId", dto.schdlUserId());
		}
		if (!ObjectUtils.isEmpty(dto.schdlSeCd())) {
			typedQuery.setParameter("schdlSeCd", dto.schdlSeCd());
			countTypedQuery.setParameter("schdlSeCd", dto.schdlSeCd());
		}
		if (!ObjectUtils.isEmpty(dto.schdlTtl())) {
			typedQuery.setParameter("schdlTtl", dto.schdlTtl());
			countTypedQuery.setParameter("schdlTtl", dto.schdlTtl());
		}
		if (!ObjectUtils.isEmpty(dto.schdlCn())) {
			typedQuery.setParameter("schdlCn", dto.schdlCn());
			countTypedQuery.setParameter("schdlCn", dto.schdlCn());
		}
		if (!ObjectUtils.isEmpty(dto.schdlBgngDt())) {
			typedQuery.setParameter("schdlBgngDt", dto.schdlBgngDt());
			countTypedQuery.setParameter("schdlBgngDt", dto.schdlBgngDt());
		}
		if (!ObjectUtils.isEmpty(dto.schdlRlsYn())) {
			typedQuery.setParameter("schdlRlsYn", dto.schdlRlsYn());
			countTypedQuery.setParameter("schdlRlsYn", dto.schdlRlsYn());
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
			countQueryResult = customCntRepository.getSchdlCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<SchdlResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<SchdlResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 일정 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public SchdlResponse findSchdl(SchdlFindQuery dto) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.schdlUserId()) ? "AND (schdlUserId = :schdlUserId OR schdlRlsYn = 'Y') \r\n"
						: "AND schdlRlsYn = 'Y'");

		String queryStr = """
				SELECT
					schdlId AS schdl_id,
					schdlUserId AS schdl_user_id,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = schdl_tbl.schdlUserId
					) AS schdl_user_nm,
					schdlSeCd AS schdl_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1030'
							AND id.cmmnCdId = schdl_tbl.schdlSeCd
					) AS schdl_se_nm,
					schdlTtl AS schdl_ttl,
					schdlCn AS schdl_cn,
					TO_CHAR(schdlBgngDt, 'YYYY-MM-DD HH24:MI:SS') AS schdl_bgng_dt,
					TO_CHAR(schdlEndDt, 'YYYY-MM-DD HH24:MI:SS') AS schdl_end_dt,
					schdlRlsYn AS schdl_rls_yn,
					useYn AS use_yn,
					TO_CHAR(regDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS reg_dt,
					rgtrId AS rgtr_id,
					TO_CHAR(mdfcnDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					SCHDL_TABLE schdl_tbl
				WHERE
					useYn = 'Y'
					AND schdlId = :schdlId
					""" + whereQuery.toString() + """
				ORDER BY
					schdl_user_nm,
					schdl_se_cd,
					schdl_bgng_dt DESC
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("schdlId", dto.schdlId());

		if (!ObjectUtils.isEmpty(dto.schdlUserId())) {
			typedQuery.setParameter("schdlUserId", dto.schdlUserId());
		}

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<SchdlResponse>() {
		});
	}
}