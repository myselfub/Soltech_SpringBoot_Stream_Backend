package kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence;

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
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 분류 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomCmmnCdClsfJpaQueryRepositoryImpl implements CustomCmmnCdClsfJpaQueryRepository {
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
	 * 공통코드 분류 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<CmmnCdClsfResponse> srchCmmnCdClsf(CmmnCdClsfSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.cmmnCdClsfId()) ? "AND cmmnCdClsfId LIKE '%' || :cmmnCdClsfId || '%' \r\n"
						: "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.cmmnCdClsfNm()) ? "AND cmmnCdClsfNm LIKE '%' || :cmmnCdClsfNm || '%' \r\n"
						: "");

		String queryStr = """
				SELECT
					cmmnCdClsfId AS cmmn_cd_clsf_id,
					cmmnCdClsfNm AS cmmn_cd_clsf_nm,
					cmmnCdClsfExpln AS cmmn_cd_clsf_expln,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					CMMN_CD_CLSF_TABLE cmmn_cd_clsf_tbl
				WHERE
					useYn = 'Y'""" + whereQuery.toString() + """
				ORDER BY
					cmmn_cd_clsf_id
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					CMMN_CD_CLSF_TABLE cmmn_cd_clsf_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.cmmnCdClsfId())) {
			typedQuery.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId());
			countTypedQuery.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId());
		}
		if (!ObjectUtils.isEmpty(dto.cmmnCdClsfNm())) {
			typedQuery.setParameter("cmmnCdClsfNm", dto.cmmnCdClsfNm());
			countTypedQuery.setParameter("cmmnCdClsfNm", dto.cmmnCdClsfNm());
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
			countQueryResult = customCntRepository.getCmmnCdClsfCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<CmmnCdClsfResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<CmmnCdClsfResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 공통코드 분류 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public CmmnCdClsfResponse findCmmnCdClsf(CmmnCdClsfFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					cmmnCdClsfId AS cmmn_cd_clsf_id,
					cmmnCdClsfNm AS cmmn_cd_clsf_nm,
					cmmnCdClsfExpln AS cmmn_cd_clsf_expln,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					CMMN_CD_CLSF_TABLE cmmn_cd_clsf_tbl
				WHERE
					useYn = 'Y'
					AND cmmnCdClsfId = :cmmnCdClsfId
				""";
		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("cmmnCdClsfId", dto.cmmnCdClsfId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<CmmnCdClsfResponse>() {
		});
	}
}