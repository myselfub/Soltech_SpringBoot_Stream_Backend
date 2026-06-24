package kr.co.soltech.groupware.atrz.presentation;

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
import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.application.service.AtrzQueryService;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzFindRequest;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import lombok.RequiredArgsConstructor;

/***
 * 결재 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz")
@RequiredArgsConstructor
public class AtrzQueryController {
	/***
	 * 결재 어플리케이션 Query 서비스 클래스
	 */
	private final AtrzQueryService atrzQueryService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 내 결재 목록 조회
	 * 
	 * @param dto           : 결재 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<AtrzResponse> srchAtrz(@ModelAttribute @Validated AtrzSrchRequest dto, BindingResult bindingResult,
			Pageable pageable, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setDrftrId(tokenUserId);
		AtrzSrchQuery queryDTO = dto.toQuery();

		return atrzQueryService.srchAtrz(queryDTO, pageable);
	}

	/***
	 * 결재 상세 조회
	 * 
	 * @param dto           : 결재 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public AtrzResponse findAtrz(@ModelAttribute @Validated AtrzFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setAprvrId(tokenUserId);
		AtrzFindQuery queryDTO = dto.toQuery();

		return atrzQueryService.findAtrz(queryDTO);
	}

	/***
	 * 내 결재 완료 목록 조회(결재할 문서)
	 * 
	 * @param dto           : 결재 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 내 결재 완료 목록
	 * @throws Exception
	 */
	@GetMapping("/cmptn")
	@CustomResponseAPI
	public Page<AtrzResponse> srchAtrzCmptn(@ModelAttribute @Validated AtrzSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setAprvrId(tokenUserId);
		AtrzSrchQuery queryDTO = dto.toQuery();

		return atrzQueryService.srchAtrzCmptn(queryDTO, pageable);
	}

	/***
	 * 내 결재 미완료 목록 조회(결재할 문서)
	 * 
	 * @param dto           : 결재 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 내 결재 미완료 목록
	 * @throws Exception
	 */
	@GetMapping("/un-cmptn")
	@CustomResponseAPI
	public Page<AtrzResponse> srchAtrzUnCmptn(@ModelAttribute @Validated AtrzSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setAprvrId(tokenUserId);
		AtrzSrchQuery queryDTO = dto.toQuery();

		return atrzQueryService.srchAtrzUnCmptn(queryDTO, pageable);
	}
}