package kr.co.soltech.groupware.menu.presentation;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.menu.application.dto.MenuDelCommand;
import kr.co.soltech.groupware.menu.application.dto.MenuUpsertCommand;
import kr.co.soltech.groupware.menu.application.service.MenuCommandService;
import kr.co.soltech.groupware.menu.presentation.dto.MenuDelRequest;
import kr.co.soltech.groupware.menu.presentation.dto.MenuUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 메뉴 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuCommandController {
	/***
	 * 메뉴 어플리케이션 Command 서비스 클래스
	 */
	private final MenuCommandService menuCommandService;

	/***
	 * 메뉴 등록/수정
	 * 
	 * @param dto           : 메뉴 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertMenu(@RequestBody @Validated MenuUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MenuUpsertCommand commandDTO = dto.toCommand();
		menuCommandService.upsertMenu(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 메뉴 등록/수정
	 * 
	 * @param dtoList        : 메뉴 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllMenu(@RequestBody @Validated List<MenuUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<MenuUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		menuCommandService.upsertAllMenu(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 메뉴 삭제
	 * 
	 * @param dto           : 메뉴 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delMenu(@ModelAttribute @Validated MenuDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MenuDelCommand commandDTO = dto.toCommand();

		menuCommandService.delMenu(commandDTO);

		return "SUCCESS_0000";
	}
}