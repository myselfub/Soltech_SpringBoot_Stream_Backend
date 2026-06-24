package kr.co.soltech.groupware.atrz.application.service;

import java.time.LocalDateTime;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.application.repository.AtrzQueryRepository;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.service.AtrzOpnnQueryService;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AtrzQueryService {
	/***
	 * 결재 Query 레포지토리 인터페이스
	 */
	private final AtrzQueryRepository atrzQueryRepository;

	/***
	 * 결재 의견 어플리케이션 Query 서비스 클래스
	 */
	private final AtrzOpnnQueryService atrzOpnnQueryService;

	/***
	 * 결재 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrz(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtrzResponse> result = atrzQueryRepository.srchAtrz(dto, pageable);
		result.stream().forEach(AtrzResponse::serialize);

		return result;
	}

	/***
	 * 결재 상세 조회
	 * 
	 * @param dto : 결재 상세 조회 Query DTO 레코드
	 * @return 결재 상세
	 * @throws Exception
	 */
	public AtrzResponse findAtrz(AtrzFindQuery dto) throws Exception {
		if (ObjectUtils.isEmpty(dto.docNo()) || !dto.docNo().matches("^\\d{4}-\\d{4}$")) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzResponse result = atrzQueryRepository.findAtrz(dto);
		if (ObjectUtils.isEmpty(result)) {
			throw CustomExceptionDTO.of("ERROR_0001", "docNo", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		result.serialize();
		AtrzOpnnSrchQuery atrzOpnnQueryDTO = AtrzOpnnSrchQuery.builder().docNo(result.getDocNo()).build();
		Page<AtrzOpnnResponse> atrzOpnnResult = atrzOpnnQueryService.srchAtrzOpnn(atrzOpnnQueryDTO, null);

		return result.toBuilder()
				.atrzData(SoltechUtils.convertResultMap(result.getAtrzData(), "yyyy-MM-dd", "HH:mm:ss"))
				.atrzOpnnList(atrzOpnnResult.getContent()).build();
	}

	/***
	 * 결재 완료 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 완료 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrzCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtrzResponse> result = atrzQueryRepository.srchAtrzCmptn(dto, pageable);
		result.stream().forEach(AtrzResponse::serialize);

		return result;
	}

	/***
	 * 결재 미완료 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 미완료 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrzUnCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtrzResponse> result = atrzQueryRepository.srchAtrzUnCmptn(dto, pageable);
		result.stream().forEach(AtrzResponse::serialize);

		return result;
	}

	/***
	 * 신규 등록시 다음으로 등록 될 문서 번호 조회
	 * 
	 * @param year : prefix의 연도
	 * @return 문서 번호
	 * @throws Exception
	 */
	public String findMaxDocNo(String year) throws Exception {
		if (ObjectUtils.isEmpty(year)) {
			year = String.valueOf(LocalDateTime.now().getYear());
		}

		return atrzQueryRepository.findMaxDocNo(year);
	}
}