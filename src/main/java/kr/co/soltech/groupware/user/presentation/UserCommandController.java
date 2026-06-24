package kr.co.soltech.groupware.user.presentation;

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

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.user.application.dto.UserDelCommand;
import kr.co.soltech.groupware.user.application.dto.UserUpsertCommand;
import kr.co.soltech.groupware.user.application.service.UserCommandService;
import kr.co.soltech.groupware.user.presentation.dto.UserDelRequest;
import kr.co.soltech.groupware.user.presentation.dto.UserUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 사용자 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserCommandController {
	/***
	 * 사용자 어플리케이션 Command 서비스 클래스
	 */
	private final UserCommandService userCommandService;

	/***
	 * 사용자 등록/수정
	 * 
	 * @param dto           사용자 등록/수정 정보 ({@link UserUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertUser(@RequestBody @Validated UserUpsertRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		UserUpsertCommand commandDTO = dto.toCommand();

		userCommandService.upsertUser(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 사용자 등록/수정
	 * 
	 * @param dtoList       : 사용자 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllMsg(@RequestBody @Validated List<UserUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<UserUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		userCommandService.upsertAllUser(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 사용자 삭제
	 * 
	 * @param dto           사용자 삭제 정보 ({@link UserUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delUser(@ModelAttribute @Validated UserDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		UserDelCommand commandDTO = dto.toCommand();

		userCommandService.delUser(commandDTO);

		return "SUCCESS_0000";
	}
}