package kr.co.soltech.groupware.atdc.infrastructure.persistence;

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
import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 근태 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtdcJpaQueryRepositoryImpl implements CustomAtdcJpaQueryRepository {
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
	 * 근태 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<AtdcResponse> srchAtdc(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcUserId()) ? "AND id.atdcUserId = :atdcUserId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcYmd()) ? "AND id.atdcYmd LIKE '%' || :atdcYmd || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcTm()) ? "AND id.atdcTm LIKE '%' || :atdcTm || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcSeCd()) ? "AND id.atdcSeCd = :atdcSeCd \r\n" : "");

		String queryStr = """
				SELECT
					id.atdcUserId AS atdc_user_id,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = atdc_tbl.id.atdcUserId
					) AS atdc_user_nm,
					id.atdcYmd AS atdc_ymd,
					id.atdcTm AS atdc_tm,
					id.atdcSeCd AS atdc_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1010'
							AND id.cmmnCdId = atdc_tbl.id.atdcSeCd
					) AS atdc_se_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATDC_TABLE atdc_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString() + """
				ORDER BY
					atdc_ymd DESC,
					atdc_tm,
					atdc_user_id
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					ATDC_TABLE atdc_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.atdcUserId())) {
			typedQuery.setParameter("atdcUserId", dto.atdcUserId());
			countTypedQuery.setParameter("atdcUserId", dto.atdcUserId());
		}
		if (!ObjectUtils.isEmpty(dto.atdcYmd())) {
			typedQuery.setParameter("atdcYmd", dto.atdcYmd());
			countTypedQuery.setParameter("atdcYmd", dto.atdcYmd());
		}
		if (!ObjectUtils.isEmpty(dto.atdcTm())) {
			typedQuery.setParameter("atdcTm", dto.atdcTm());
			countTypedQuery.setParameter("atdcTm", dto.atdcTm());
		}
		if (!ObjectUtils.isEmpty(dto.atdcSeCd())) {
			typedQuery.setParameter("atdcSeCd", dto.atdcSeCd());
			countTypedQuery.setParameter("atdcSeCd", dto.atdcSeCd());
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
			countQueryResult = customCntRepository.getAtdcCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0,
					queryResult.size() == 0 ? 1 : queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtdcResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtdcResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 근태 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public AtdcResponse findAtdc(AtdcFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					id.atdcUserId AS atdc_user_id,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = atdc_tbl.id.atdcUserId
					) AS atdc_user_nm,
					id.atdcYmd AS atdc_ymd,
					id.atdcTm AS atdc_tm,
					id.atdcSeCd AS atdc_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1010'
							AND id.cmmnCdId = atdc_tbl.id.atdcSeCd
					) AS atdc_se_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATDC_TABLE atdc_tbl
				WHERE
					useYn = 'Y'
					AND id.atdcUserId = :atdcUserId
					AND id.atdcYmd = :atdcYmd
					AND id.atdcTm = :atdcTm
					AND id.atdcSeCd = :atdcSeCd
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("atdcUserId", dto.atdcUserId()).setParameter("atdcYmd", dto.atdcYmd())
				.setParameter("atdcTm", dto.atdcTm()).setParameter("atdcSeCd", dto.atdcSeCd());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<AtdcResponse>() {
		});
	}

	/***
	 * 근태 정보 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<AtdcResponse> srchAtdcInfo(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcUserId()) ? "AND id.atdcUserId = :atdcUserId \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcYmd()) ? "AND id.atdcYmd LIKE '%' || :atdcYmd || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcTm()) ? "AND id.atdcTm LIKE '%' || :atdcTm || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.atdcSeCd()) ? "AND id.atdcSeCd = :atdcSeCd \r\n" : "");

		String queryStr = """
				SELECT
					id.atdcUserId AS atdc_user_id,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = atdc_tbl.id.atdcUserId
					) AS atdc_user_nm,
					id.atdcYmd AS atdc_ymd,
					(
						CASE
							WHEN id.atdcSeCd = '00000' /*** 출근 */
							THEN MIN(atdcTm)
							ELSE MAX(atdcTm)
						END
					) AS atdc_tm,
					id.atdcSeCd AS atdc_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1010'
							AND id.cmmnCdId = atdc_tbl.id.atdcSeCd
					) AS atdc_se_nm,
					MAX(useYn) AS use_yn,
					MIN(regDt) AS reg_dt,
					MIN(rgtrId) AS rgtr_id,
					MAX(mdfcnDt) AS mdfcn_dt,
					MAX(mdfrId) AS mdfr_id
				FROM
					ATDC_TABLE atdc_tbl
				WHERE
					useYn = 'Y'""" + whereQuery.toString() + """
				GROUP BY
					id.atdcUserId,
					id.atdcYmd,
					id.atdcSeCd
				ORDER BY
					atdc_ymd DESC,
					atdc_tm,
					atdc_user_id
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM (
					SELECT
						id.atdcUserId AS atdc_user_id
					FROM
						ATDC_TABLE atdc_tbl
					WHERE
						useYn = 'Y'
					""" + whereQuery.toString() + """
					GROUP BY
						id.atdcUserId,
						id.atdcYmd,
						id.atdcSeCd
				)
				""";
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.atdcUserId())) {
			typedQuery.setParameter("atdcUserId", dto.atdcUserId());
			countTypedQuery.setParameter("atdcUserId", dto.atdcUserId());
		}
		if (!ObjectUtils.isEmpty(dto.atdcYmd())) {
			typedQuery.setParameter("atdcYmd", dto.atdcYmd());
			countTypedQuery.setParameter("atdcYmd", dto.atdcYmd());
		}
		if (!ObjectUtils.isEmpty(dto.atdcTm())) {
			typedQuery.setParameter("atdcTm", dto.atdcTm());
			countTypedQuery.setParameter("atdcTm", dto.atdcTm());
		}
		if (!ObjectUtils.isEmpty(dto.atdcSeCd())) {
			typedQuery.setParameter("atdcSeCd", dto.atdcSeCd());
			countTypedQuery.setParameter("atdcSeCd", dto.atdcSeCd());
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
			countQueryResult = customCntRepository.getAtdcInfoCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0,
					queryResult.size() == 0 ? 1 : queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtdcResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtdcResponse>>() {
				}), pageable, countQueryResult);
	}
}