package kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence;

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
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 결재 의견 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzOpnnJpaQueryRepositoryImpl implements CustomAtrzOpnnJpaQueryRepository {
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
	 * 결재 의견 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<AtrzOpnnResponse> srchAtrzOpnn(AtrzOpnnSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.docNo()) ? "AND docNo = :docNo \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.rgtrId()) ? "AND rgtrId = :rgtrId \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.regDt()) ? "AND TO_CHAR(regDt, 'YYYYMMDD') LIKE '%' || :regDt || '%' \r\n"
						: "");

		String queryStr = """
				SELECT
					opnnId AS opnn_id,
					opnnUpId AS opnn_up_id,
					docNo AS doc_no,
					opnnCn AS opnn_cn,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = atrz_opnn_tbl.rgtrId
					) AS rgtr_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATRZ_OPNN_TABLE atrz_opnn_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					doc_no DESC,
					opnn_id DESC
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					ATRZ_OPNN_TABLE atrz_opnn_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.docNo())) {
			typedQuery.setParameter("docNo", dto.docNo());
			countTypedQuery.setParameter("docNo", dto.docNo());
		}
		if (!ObjectUtils.isEmpty(dto.rgtrId())) {
			typedQuery.setParameter("rgtrId", dto.rgtrId());
			countTypedQuery.setParameter("rgtrId", dto.rgtrId());
		}
		if (!ObjectUtils.isEmpty(dto.regDt())) {
			typedQuery.setParameter("regDt", dto.regDt());
			countTypedQuery.setParameter("regDt", dto.regDt());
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
			countQueryResult = customCntRepository.getAtrzOpnnCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0,
					queryResult.size() == 0 ? 1 : queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<AtrzOpnnResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtrzOpnnResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 결재 의견 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public AtrzOpnnResponse findAtrzOpnn(AtrzOpnnFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					opnnId AS opnn_id,
					opnnUpId AS opnn_up_id,
					docNo AS doc_no,
					opnnCn AS opnn_cn,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = atrz_opnn_tbl.rgtrId
					) AS rgtr_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATRZ_OPNN_TABLE atrz_opnn_tbl
				WHERE
					useYn = 'Y'
					AND opnnId = :opnnId
					AND rgtrId = :rgtrId
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("opnnId", dto.opnnId()).setParameter("rgtrId", dto.rgtrId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<AtrzOpnnResponse>() {
		});
	}
}