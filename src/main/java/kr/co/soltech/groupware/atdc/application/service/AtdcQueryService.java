package kr.co.soltech.groupware.atdc.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.application.repository.AtdcQueryRepository;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 근태 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AtdcQueryService {
	/***
	 * 근태 Query 레포지토리 인터페이스
	 */
	private final AtdcQueryRepository atdcQueryRepository;

	/***
	 * 근태 목록 조회
	 * 
	 * @param dto      : 근태 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 근태 목록
	 * @throws Exception
	 */
	public Page<AtdcResponse> srchAtdc(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtdcResponse> result = atdcQueryRepository.srchAtdc(dto, pageable);
		result.stream().forEach(AtdcResponse::serialize);

		return result;
	}

	/***
	 * 근태 상세 조회
	 * 
	 * @param dto : 근태 상세 조회 Query DTO 레코드
	 * @return 근태 상세
	 * @throws Exception
	 */
	public AtdcResponse findAtdc(AtdcFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtdcResponse result = atdcQueryRepository.findAtdc(dto);
		result.serialize();

		return result;
	}

	/***
	 * 근태 정보 목록 조회
	 * 
	 * @param dto      : 근태 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 근태 정보 목록
	 * @throws Exception
	 */
	public Page<AtdcResponse> srchAtdcInfo(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtdcResponse> result = atdcQueryRepository.srchAtdcInfo(dto, pageable);
		result.stream().forEach(AtdcResponse::serialize);

		return result;
	}
}