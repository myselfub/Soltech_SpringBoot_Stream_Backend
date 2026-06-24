package kr.co.soltech.groupware.atrz.opnn.presentation;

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
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.service.AtrzOpnnQueryService;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnFindRequest;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import lombok.RequiredArgsConstructor;

/***
 * 결재 의견 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz/opnn")
@RequiredArgsConstructor
public class AtrzOpnnQueryController {
	/***
	 * 결재 의견 어플리케이션 Command 서비스 클래스
	 */
	private final AtrzOpnnQueryService atrzOpnnQueryService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 결재 의견 목록 조회
	 * 
	 * @param dto           : 결재 의견 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 의견 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<AtrzOpnnResponse> srchAtrzOpnn(@ModelAttribute @Validated AtrzOpnnSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtrzOpnnSrchQuery qeuryDTO = dto.toQuery();

		return atrzOpnnQueryService.srchAtrzOpnn(qeuryDTO, pageable);
	}

	/***
	 * 결재 의견 상세 조회
	 * 
	 * @param dto           : 결재 의견 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 의견 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public AtrzOpnnResponse findAtrzOpnn(@ModelAttribute @Validated AtrzOpnnFindRequest dto,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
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
		dto.setUserId(tokenUserId);
		AtrzOpnnFindQuery qeuryDTO = dto.toQuery();

		return atrzOpnnQueryService.findAtrzOpnn(qeuryDTO);
	}

	/***
	 * 내 결재 의견 목록 조회
	 * 
	 * @param dto           : 결재 의견 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 의견 목록
	 * @throws Exception
	 */
	@GetMapping("/my")
	@CustomResponseAPI
	public Page<AtrzOpnnResponse> srchMyAtrzOpnn(@ModelAttribute @Validated AtrzOpnnSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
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
		dto.setUserId(tokenUserId);
		AtrzOpnnSrchQuery qeuryDTO = dto.toQuery();

		return atrzOpnnQueryService.srchAtrzOpnn(qeuryDTO, pageable);
	}
}