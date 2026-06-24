package kr.co.soltech.groupware.schdl.presentation;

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
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.application.service.SchdlQueryService;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlFindRequest;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlResponse;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlSrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 일정 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/schdl")
@RequiredArgsConstructor
public class SchdlQueryController {
	/***
	 * 일정 어플리케이션 Query 서비스 클래스
	 */
	private final SchdlQueryService schdlQueryService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 공개 일정 목록 조회
	 * 
	 * @param dto           일정 목록 조회 조건 ({@link SchdlSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @return 일정 목록 ({@link SchdlResponse})
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<SchdlResponse> srchSchdl(@ModelAttribute @Validated SchdlSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		dto.setReleaseYn(YesNoTypeEnum.Y);
		SchdlSrchQuery queryDTO = dto.toQuery();

		return schdlQueryService.srchSchdl(queryDTO, pageable);
	}

	/***
	 * 일정 상세 조회
	 * 
	 * @param dto           일정 상세 조회 조건 ({@link SchdlFindRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 일정 상세 ({@link SchdlResponse})
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public SchdlResponse findSchdl(@ModelAttribute @Validated SchdlFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		String tokenUserId = jwtProvider.getUserId(request);
		dto.deserialize();
		if (!ObjectUtils.isEmpty(tokenUserId)) {
			dto.setUserId(tokenUserId);
		}
		SchdlFindQuery queryDTO = dto.toQuery();

		return schdlQueryService.findSchdl(queryDTO);
	}

	/***
	 * 내 일정 목록 조회
	 * 
	 * @param dto           일정 목록 조회 조건 ({@link SchdlSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 일정 목록 ({@link SchdlResponse})
	 * @throws Exception
	 */
	@GetMapping("/my")
	@CustomResponseAPI
	public Page<SchdlResponse> srchMySchdl(@ModelAttribute @Validated SchdlSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setUserId(tokenUserId);
		SchdlSrchQuery queryDTO = dto.toQuery();

		return schdlQueryService.srchSchdl(queryDTO, pageable);
	}
}