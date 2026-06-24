package kr.co.soltech.groupware.hldy.infrastructure.persistence;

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
import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyResponse;
import lombok.RequiredArgsConstructor;

/***
 * 휴일 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomHldyJpaQueryRepositoryImpl implements CustomHldyJpaQueryRepository {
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
	 * 휴일 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<HldyResponse> srchHldy(HldySrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.hldyYmd()) ? "AND id.hldyYmd LIKE '%' || :hldyYmd || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.hldyYmdSn()) && dto.hldyYmdSn() > 0 ? "AND id.hldyYmdSn = :hldyYmdSn \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.hldyNm()) ? "AND hldyNm LIKE '%' || :hldyNm || '%' \r\n" : "");

		String queryStr = """
				SELECT
					id.hldyYmd AS hldy_ymd,
					id.hldyYmdSn AS hldy_ymd_sn,
					hldyNm AS hldy_nm,
					hldyRmrk AS hldy_rmrk,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					HLDY_TABLE hldy_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					hldy_ymd DESC,
					hldy_ymd_sn
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					HLDY_TABLE hldy_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.hldyYmd())) {
			typedQuery.setParameter("hldyYmd", dto.hldyYmd());
			countTypedQuery.setParameter("hldyYmd", dto.hldyYmd());
		}
		if (!ObjectUtils.isEmpty(dto.hldyYmdSn()) && dto.hldyYmdSn() > 0) {
			typedQuery.setParameter("hldyYmdSn", dto.hldyYmdSn());
			countTypedQuery.setParameter("hldyYmdSn", dto.hldyYmdSn());
		}
		if (!ObjectUtils.isEmpty(dto.hldyNm())) {
			typedQuery.setParameter("hldyNm", dto.hldyNm());
			countTypedQuery.setParameter("hldyNm", dto.hldyNm());
		}

		List<Map> queryResult = typedQuery.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getHldyCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<HldyResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<HldyResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 휴일 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public HldyResponse findHldy(HldyFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					id.hldyYmd AS hldy_ymd,
					id.hldyYmdSn AS hldy_ymd_sn,
					hldyNm AS hldy_nm,
					hldyRmrk AS hldy_rmrk,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					HLDY_TABLE hldy_tbl
				WHERE
					useYn = 'Y'
					AND id.hldyYmd = :hldyYmd
					AND id.hldyYmdSn = :hldyYmdSn
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("hldyYmd", dto.hldyYmd()).setParameter("hldyYmdSn", dto.hldyYmdSn());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<HldyResponse>() {
		});
	}
}