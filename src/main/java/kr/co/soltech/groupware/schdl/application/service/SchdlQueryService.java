package kr.co.soltech.groupware.schdl.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.application.repository.SchdlQueryRepository;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 일정 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SchdlQueryService {
	/***
	 * 일정 Query 레포지토리 인터페이스
	 */
	private final SchdlQueryRepository schdlQueryRepository;

	/***
	 * 일정 목록 조회
	 * 
	 * @param dto      일정 목록 조회 조건 ({@link SchdlSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 일정 목록 ({@link SchdlResponse})
	 * @throws Exception
	 */
	public Page<SchdlResponse> srchSchdl(SchdlSrchQuery dto, Pageable pageable) throws Exception {
		Page<SchdlResponse> result = schdlQueryRepository.srchSchdl(dto, pageable);
		result.stream().forEach(SchdlResponse::serialize);

		return result;
	}

	/***
	 * 일정 상세 조회
	 * 
	 * @param dto 일정 상세 조회 조건 ({@link SchdlFindQuery})
	 * @return 일정 상세 ({@link SchdlResponse})
	 * @throws Exception
	 */
	public SchdlResponse findSchdl(SchdlFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		try {
			SoltechUtils.base62Decode(dto.schdlId());
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "schdlId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		SchdlResponse result = schdlQueryRepository.findSchdl(dto);
		result.serialize();

		return result;
	}
}