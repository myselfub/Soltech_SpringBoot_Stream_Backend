package kr.co.soltech.groupware.atrz.opnn.presentation;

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

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnDelCommand;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnUpsertCommand;
import kr.co.soltech.groupware.atrz.opnn.application.service.AtrzOpnnCommandService;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnDelRequest;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import lombok.RequiredArgsConstructor;

/***
 * 결재 의견 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz/opnn")
@RequiredArgsConstructor
public class AtrzOpnnCommandController {
	/***
	 * 결재 의견 어플리케이션 Command 서비스 클래스
	 */
	private final AtrzOpnnCommandService atrzOpnnCommandService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 결재 의견 등록/수정
	 * 
	 * @param dto           : 결재 의견 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAtrzOpnn(@RequestBody @Validated AtrzOpnnUpsertRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		String tokenUserId = jwtProvider.getUserId(request);
		dto.deserialize();
		dto.setUserId(tokenUserId);
		AtrzOpnnUpsertCommand commandDTO = dto.toCommand();

		atrzOpnnCommandService.upsertAtrzOpnn(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 결재 의견 삭제
	 * 
	 * @param dto           : 결재 의견 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delAtrzOpnn(@ModelAttribute @Validated AtrzOpnnDelRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		dto.deserialize();
		dto.setUserId(tokenUserId);
		AtrzOpnnDelCommand commandDTO = dto.toCommand();

		atrzOpnnCommandService.delAtrzOpnn(commandDTO);

		return "SUCCESS_0000";
	}
}