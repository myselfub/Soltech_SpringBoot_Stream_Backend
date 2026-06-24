package kr.co.soltech.groupware.file.infrastructure.persistence;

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
import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.presentation.dto.FileResponse;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import lombok.RequiredArgsConstructor;

/***
 * 파일 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomFileJpaQueryRepositoryImpl implements CustomFileJpaQueryRepository {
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
	 * 파일 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<FileResponse> srchFile(FileSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.dmnClsfId()) ? "AND dmnClsfId LIKE '%' || :dmnClsfId || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.fileNm()) ? "AND fileNm LIKE '%' || :fileNm || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.fileExtnNm()) ? "AND fileExtnNm LIKE '%' || :fileExtnNm || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.fileSz()) ? "AND fileSz >= :fileSz \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.rgtrId()) ? "AND rgtrId LIKE '%' || :rgtrId || '%' \r\n" : "");
		whereQuery.append(
				!ObjectUtils.isEmpty(dto.regDt()) ? "AND TO_CHAR(regDt, 'YYYYMMDD') LIKE '%' || :regDt || '%' \r\n"
						: "");

		String queryStr = """
				SELECT
					fileId AS file_id,
					dmnClsfId AS dmn_clsf_id,
					fileNm AS file_nm,
					filePath AS file_path,
					orgnflNm AS orgnfl_nm,
					fileExtnNm AS file_extn_nm,
					fileSz AS file_sz,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = file_tbl.rgtrId
					) AS rgtr_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					FILE_TABLE file_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					file_id DESC
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					FILE_TABLE file_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.dmnClsfId())) {
			typedQuery.setParameter("dmnClsfId", dto.dmnClsfId());
			countTypedQuery.setParameter("dmnClsfId", dto.dmnClsfId());
		}
		if (!ObjectUtils.isEmpty(dto.fileNm())) {
			typedQuery.setParameter("fileNm", dto.fileNm());
			countTypedQuery.setParameter("fileNm", dto.fileNm());
		}
		if (!ObjectUtils.isEmpty(dto.fileExtnNm())) {
			typedQuery.setParameter("fileExtnNm", dto.fileExtnNm());
			countTypedQuery.setParameter("fileExtnNm", dto.fileExtnNm());
		}
		if (!ObjectUtils.isEmpty(dto.fileSz())) {
			typedQuery.setParameter("fileSz", dto.fileSz());
			countTypedQuery.setParameter("fileSz", dto.fileSz());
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
			countQueryResult = customCntRepository.getFileCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<FileResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<FileResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 파일 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public FileResponse findFile(FileFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					fileId AS file_id,
					dmnClsfId AS dmn_clsf_id,
					fileNm AS file_nm,
					filePath AS file_path,
					orgnflNm AS orgnfl_nm,
					fileExtnNm AS file_extn_nm,
					fileSz AS file_sz,
					(
						SELECT
							userNm
						FROM
							USER_TABLE
						WHERE
							useYn = 'Y'
							AND userId = file_tbl.rgtrId
					) AS rgtr_nm,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					FILE_TABLE file_tbl
				WHERE
					useYn = 'Y'
					AND fileId = :fileId
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("fileId", dto.fileId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<FileResponse>() {
		});
	}
}