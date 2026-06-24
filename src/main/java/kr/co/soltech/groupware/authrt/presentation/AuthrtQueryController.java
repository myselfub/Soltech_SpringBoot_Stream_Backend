package kr.co.soltech.groupware.authrt.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.application.service.AuthrtQueryService;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtFindRequest;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtResponse;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 권한 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/authrt")
@RequiredArgsConstructor
public class AuthrtQueryController {
	/***
	 * 권한 어플리케이션 Query 서비스 클래스
	 */
	private final AuthrtQueryService authrtQueryService;

	/***
	 * 권한별 메뉴 목록 조회
	 * 
	 * @param dto           : 권한 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 권한별 메뉴 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<AuthrtResponse> srchAuthrt(@ModelAttribute @Validated AuthrtSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AuthrtSrchQuery queryDTO = dto.toQuery();

		return authrtQueryService.srchAuthrt(queryDTO, pageable);
	}

	/***
	 * 권한 상세 조회
	 * 
	 * @param dto           : 권한 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 권한 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public AuthrtResponse findAuthrt(@ModelAttribute @Validated AuthrtFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AuthrtFindQuery queryDTO = dto.toQuery();

		return authrtQueryService.findAuthrt(queryDTO);
	}
}