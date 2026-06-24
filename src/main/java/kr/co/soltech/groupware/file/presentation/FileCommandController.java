package kr.co.soltech.groupware.file.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.file.application.dto.FileDelCommand;
import kr.co.soltech.groupware.file.application.service.FileCommandService;
import kr.co.soltech.groupware.file.presentation.dto.FileDelRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 파일 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileCommandController {
	/***
	 * 파일 어플리케이션 Command 서비스 클래스
	 */
	private final FileCommandService fileCommandService;

	/***
	 * 파일 삭제
	 * 
	 * @param dto           : 파일 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delFile(@ModelAttribute @Validated FileDelRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		FileDelCommand commandDTO = dto.toCommand();

		fileCommandService.delFile(commandDTO);

		return "SUCCESS_0000";
	}
}