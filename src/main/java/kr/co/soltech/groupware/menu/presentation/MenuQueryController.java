package kr.co.soltech.groupware.menu.presentation;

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

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.application.service.MenuQueryService;
import kr.co.soltech.groupware.menu.presentation.dto.MenuFindRequest;
import kr.co.soltech.groupware.menu.presentation.dto.MenuResponse;
import kr.co.soltech.groupware.menu.presentation.dto.MenuSrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 메뉴 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuQueryController {
	/***
	 * 메뉴 어플리케이션 Query 서비스 클래스
	 */
	private final MenuQueryService menuQueryService;

	/***
	 * 메뉴 목록 조회
	 * 
	 * @param dto           : 메뉴 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 메뉴 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<MenuResponse> srchMenu(@ModelAttribute @Validated MenuSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MenuSrchQuery queryDTO = dto.toQuery();

		return menuQueryService.srchMenu(queryDTO, pageable);
	}

	/***
	 * 메뉴 상세 조회
	 * 
	 * @param dto           : 메뉴 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 메뉴 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public MenuResponse findMenu(@ModelAttribute @Validated MenuFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MenuFindQuery queryDTO = dto.toQuery();

		return menuQueryService.findMenu(queryDTO);
	}
}