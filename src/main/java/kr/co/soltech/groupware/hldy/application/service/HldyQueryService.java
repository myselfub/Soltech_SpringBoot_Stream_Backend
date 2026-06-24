package kr.co.soltech.groupware.hldy.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.application.repository.HldyQueryRepository;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴일 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HldyQueryService {
	/***
	 * 휴일 Query 레포지토리 인터페이스
	 */
	private final HldyQueryRepository hldyQueryRepository;

	/***
	 * 휴일 목록 조회
	 * 
	 * @param dto      : 휴일 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 휴일 목록
	 * @throws Exception
	 */
	@Cacheable(value = "srchHldy", key = "(#p0.hldyYmd == null ? '' : #p0.hldyYmd) + '-' + (#p1 == null ? '' : #p1.pageSize + '-' + #p1.pageNumber)")
	public Page<HldyResponse> srchHldy(HldySrchQuery dto, Pageable pageable) throws Exception {
		Page<HldyResponse> result = hldyQueryRepository.srchHldy(dto, pageable);
		result.stream().forEach(HldyResponse::serialize);

		return result;
	}

	/***
	 * 휴일 상세 조회
	 * 
	 * @param dto : 휴일 상세 조회 Query DTO 레코드
	 * @return 휴일 상세
	 * @throws Exception
	 */
	public HldyResponse findHldy(HldyFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		HldyResponse result = hldyQueryRepository.findHldy(dto);
		result.serialize();

		return result;
	}
}