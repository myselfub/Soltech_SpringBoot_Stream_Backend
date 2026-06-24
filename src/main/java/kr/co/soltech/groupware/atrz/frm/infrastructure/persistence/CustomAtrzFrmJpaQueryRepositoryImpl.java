package kr.co.soltech.groupware.atrz.frm.infrastructure.persistence;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 결재 양식 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzFrmJpaQueryRepositoryImpl implements CustomAtrzFrmJpaQueryRepository {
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
	 * 결재 양식 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Slice<AtrzFrmResponse> srchAtrzFrm(AtrzFrmSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.docSeCd()) ? "AND docSeCd LIKE '%' || :docSeCd || '%' \r\n" : "");

		String queryStr = """
				SELECT
					docSeCd AS doc_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1000'
							AND id.cmmnCdId = atrz_frm_tbl.docSeCd
					) AS doc_se_nm,
					atrzFrmData AS atrz_frm_data,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATRZ_FRM_TABLE atrz_frm_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					doc_se_cd
				""" + (!ObjectUtils.isEmpty(pageable) ? "LIMIT :LIMIT OFFSET :OFFSET" : "");
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					ATRZ_FRM_TABLE atrz_frm_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.docSeCd())) {
			typedQuery.setParameter("docSeCd", dto.docSeCd());
			countTypedQuery.setParameter("docSeCd", dto.docSeCd());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			typedQuery.setParameter("LIMIT", pageable.getPageSize());
			typedQuery.setParameter("OFFSET", pageable.getPageNumber() * pageable.getPageSize());
		}

		List<Map> queryResult = typedQuery.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		boolean hasNext = false;
		if (!ObjectUtils.isEmpty(pageable)) {
			long countQueryResult = customCntRepository.getAtrzFrmCnt(countTypedQuery, dto);
			hasNext = pageable.getPageNumber() * pageable.getPageSize() + pageable.getPageSize() < countQueryResult;
		} else {
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new SliceImpl<AtrzFrmResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<AtrzFrmResponse>>() {
				}), pageable, hasNext);
	}

	/***
	 * 결재 양식 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public AtrzFrmResponse findAtrzFrm(AtrzFrmFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					docSeCd AS doc_se_cd,
					(
						SELECT
							cmmnCdNm
						FROM
							CMMN_CD_TABLE
						WHERE
							useYn = 'Y'
							AND id.cmmnCdClsfId = '[ORG_CODE]_1000'
							AND id.cmmnCdId = atrz_frm_tbl.docSeCd
					) AS doc_se_nm,
					atrzFrmData AS atrz_frm_data,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					ATRZ_FRM_TABLE atrz_frm_tbl
				WHERE
					useYn = 'Y'
					AND docSeCd = :docSeCd
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("docSeCd", dto.docSeCd());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<AtrzFrmResponse>() {
		});
	}
}