package kr.co.soltech.groupware.hldy.presentation;

import java.time.Duration;
import java.time.LocalDateTime;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.global.config.SchedulingConfig;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.application.service.HldyQueryService;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyFindRequest;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyResponse;
import kr.co.soltech.groupware.hldy.presentation.dto.HldySrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 휴일 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/hldy")
@RequiredArgsConstructor
public class HldyQueryController {
	/***
	 * 휴일 어플리케이션 Query 서비스 클래스
	 */
	private final HldyQueryService hldyQueryService;

	/***
	 * 스케쥴러 관련 설정 클래스
	 */
	private final SchedulingConfig schedulingConfig;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 휴일 목록 조회
	 * 
	 * @param dto           : 휴일 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 휴일 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<HldyResponse> srchHldy(@ModelAttribute @Validated HldySrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		HldySrchQuery queryDTO = dto.toQuery();

		return hldyQueryService.srchHldy(queryDTO, pageable);
	}

	/***
	 * 휴일 상세 조회
	 * 
	 * @param dto           : 휴일 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 휴일 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public HldyResponse findHldy(@ModelAttribute @Validated HldyFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		HldyFindQuery queryDTO = dto.toQuery();

		return hldyQueryService.findHldy(queryDTO);
	}

	/***
	 * 휴일 API 호출
	 * 
	 * @return 성공/에러
	 * @throws Exception
	 */
	@GetMapping("/api")
	@CustomResponseAPI
	public String runHldyApiScheduling(@RequestParam(name = "year") String year, HttpServletRequest request)
			throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		try {
			LocalDateTime lastHldyApiDateTime = schedulingConfig.getLastHldyApiDateTime();
			if (!ObjectUtils.isEmpty(lastHldyApiDateTime)
					&& Duration.between(lastHldyApiDateTime, LocalDateTime.now()).toMinutes() / 60.0 > 8.0) {
				// TODO : 메세지 변경
				throw CustomExceptionDTO.of("쿨타임", HttpStatus.INTERNAL_SERVER_ERROR.value(), new Exception(""));
			}
			schedulingConfig.runHldyApiScheduling(tokenUserId, year);
		} catch (CustomExceptionDTO ce) {
			throw ce;
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.INTERNAL_SERVER_ERROR.value(), e);
		}

		return "SUCCESS_0000";
	}
}