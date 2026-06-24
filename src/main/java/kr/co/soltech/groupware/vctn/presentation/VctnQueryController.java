package kr.co.soltech.groupware.vctn.presentation;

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
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.application.service.VctnQueryService;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnFindRequest;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnResponse;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnSrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 휴가 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/vctn")
@RequiredArgsConstructor
public class VctnQueryController {
	/***
	 * 휴가 어플리케이션 Query 서비스 클래스
	 */
	private final VctnQueryService vctnQueryService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 휴가 목록 조회
	 * 
	 * @param dto           휴가 목록 조회 조건 ({@link VctnSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @return 휴가 정보 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<VctnResponse> srchVctn(@ModelAttribute @Validated VctnSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		VctnSrchQuery queryDTO = dto.toQuery();

		return vctnQueryService.srchVctn(queryDTO, pageable);
	}

	/***
	 * 휴가 상세 조회
	 * 
	 * @param dto           휴가 상세 조회 조건 ({@link VctnFindRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 휴가 정보 상세 ({@link VctnResponse})
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public VctnResponse findVctn(@ModelAttribute @Validated VctnFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		VctnFindQuery queryDTO = dto.toQuery();

		return vctnQueryService.findVctn(queryDTO);
	}

	/***
	 * 내 휴가 목록 조회
	 * 
	 * @param dto           휴가 목록 조회 조건 ({@link VctnSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 내 휴가 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	@GetMapping("/my")
	@CustomResponseAPI
	public Page<VctnResponse> srchMyVctn(@ModelAttribute @Validated VctnSrchRequest dto, Pageable pageable,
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
		VctnSrchQuery queryDTO = dto.toQuery();

		return vctnQueryService.srchVctn(queryDTO, pageable);
	}

	/***
	 * 휴가 정보 목록 조회
	 * 
	 * @param dto           휴가 목록 조회 조건 ({@link VctnSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 휴가 정보 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	@GetMapping("/info")
	@CustomResponseAPI
	public Page<VctnResponse> srchVctnInfo(@ModelAttribute @Validated VctnSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		VctnSrchQuery queryDTO = dto.toQuery();

		return vctnQueryService.srchVctnInfo(queryDTO, pageable);
	}

	/***
	 * 내 휴가 정보 목록 조회
	 * 
	 * @param dto           휴가 목록 조회 조건 ({@link VctnSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 휴가 정보 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	@GetMapping("/my/info")
	@CustomResponseAPI
	public Page<VctnResponse> srchMyVctnInfo(@ModelAttribute @Validated VctnSrchRequest dto, Pageable pageable,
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
		VctnSrchQuery queryDTO = dto.toQuery();

		return vctnQueryService.srchVctnInfo(queryDTO, pageable);
	}
}