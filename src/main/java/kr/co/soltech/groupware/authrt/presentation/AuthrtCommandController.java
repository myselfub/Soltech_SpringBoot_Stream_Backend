package kr.co.soltech.groupware.authrt.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtDelCommand;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtUpsertCommand;
import kr.co.soltech.groupware.authrt.application.service.AuthrtCommandService;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtDelRequest;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 권한 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/authrt")
@RequiredArgsConstructor
public class AuthrtCommandController {
	/***
	 * 권한 어플리케이션 Command 서비스 클래스
	 */
	private final AuthrtCommandService authrtCommandService;

	/***
	 * 권한 등록/수정
	 * 
	 * @param dto           : 권한 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAuthrt(@RequestBody @Validated AuthrtUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AuthrtUpsertCommand commandDTO = dto.toCommand();

		authrtCommandService.upsertAuthrt(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 권한 삭제
	 * 
	 * @param dto           : 권한 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delAuthrt(@ModelAttribute @Validated AuthrtDelRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AuthrtDelCommand commandDTO = dto.toCommand();

		authrtCommandService.delAuthrt(commandDTO);

		return "SUCCESS_0000";
	}
}