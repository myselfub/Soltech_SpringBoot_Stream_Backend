package kr.co.soltech.groupware.atrz.opnn.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.repository.AtrzOpnnQueryRepository;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 의견 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AtrzOpnnQueryService {
	/***
	 * 결재 의견 Query 레포지토리 인터페이스
	 */
	private final AtrzOpnnQueryRepository atrzOpnnQueryRepository;

	/***
	 * 결재 의견 목록 조회
	 * 
	 * @param dto      : 결재 의견 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 의견 목록
	 * @throws Exception
	 */
	public Page<AtrzOpnnResponse> srchAtrzOpnn(AtrzOpnnSrchQuery dto, Pageable pageable) throws Exception {
		Page<AtrzOpnnResponse> result = atrzOpnnQueryRepository.srchAtrzOpnn(dto, pageable);
		result.stream().forEach(AtrzOpnnResponse::serialize);

		return result;
	}

	/***
	 * 결재 의견 상세 조회
	 * 
	 * @param dto : 결재 의견 상세 조회 Query DTO 레코드
	 * @return 결재 의견 상세
	 * @throws Exception
	 */
	public AtrzOpnnResponse findAtrzOpnn(AtrzOpnnFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		try {
			SoltechUtils.base62Decode(dto.opnnId());
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "opnnId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzOpnnResponse result = atrzOpnnQueryRepository.findAtrzOpnn(dto);
		result.serialize();

		return result;
	}
}