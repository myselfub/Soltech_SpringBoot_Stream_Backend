package kr.co.soltech.groupware.atdc.presentation;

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
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.application.service.AtdcQueryService;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcFindRequest;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcResponse;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import lombok.RequiredArgsConstructor;

/***
 * 근태 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atdc")
@RequiredArgsConstructor
public class AtdcQueryController {
	/***
	 * 근태 어플리케이션 Query 서비스 클래스
	 */
	private final AtdcQueryService atdcQueryService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 근태 목록 조회
	 * 
	 * @param dto           : 근태 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 근태 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<AtdcResponse> srchAtdc(@ModelAttribute @Validated AtdcSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtdcSrchQuery queryDTO = dto.toQuery();

		return atdcQueryService.srchAtdc(queryDTO, pageable);
	}

	/***
	 * 근태 상세 조회
	 * 
	 * @param dto           : 근태 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 근태 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public AtdcResponse findAtdc(@ModelAttribute @Validated AtdcFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtdcFindQuery queryDTO = dto.toQuery();

		return atdcQueryService.findAtdc(queryDTO);
	}

	/***
	 * 내 근태 목록 조회
	 * 
	 * @param dto           : 근태 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 근태 목록
	 * @throws Exception
	 */
	@GetMapping("/my")
	@CustomResponseAPI
	public Page<AtdcResponse> srchMyAtdc(@ModelAttribute @Validated AtdcSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setUserId(tokenUserId);
		AtdcSrchQuery queryDTO = dto.toQuery();

		return atdcQueryService.srchAtdc(queryDTO, pageable);
	}

	/***
	 * 근태 정보 목록 조회
	 * 
	 * @param dto           : 근태 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 근태 정보 목록
	 * @throws Exception
	 */
	@GetMapping("/info")
	@CustomResponseAPI
	public Page<AtdcResponse> srchAtdcInfo(@ModelAttribute @Validated AtdcSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtdcSrchQuery queryDTO = dto.toQuery();

		return atdcQueryService.srchAtdcInfo(queryDTO, pageable);
	}

	/***
	 * 내 근태 정보 목록 조회
	 * 
	 * @param dto           : 근태 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 근태 정보 목록
	 * @throws Exception
	 */
	@GetMapping("/my/info")
	@CustomResponseAPI
	public Page<AtdcResponse> srchMyAtdcInfo(@ModelAttribute @Validated AtdcSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setUserId(tokenUserId);
		AtdcSrchQuery queryDTO = dto.toQuery();

		return atdcQueryService.srchAtdcInfo(queryDTO, pageable);
	}
}