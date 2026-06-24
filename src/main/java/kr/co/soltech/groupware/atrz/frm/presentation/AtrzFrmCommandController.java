package kr.co.soltech.groupware.atrz.frm.presentation;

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
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmDelCommand;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmUpsertCommand;
import kr.co.soltech.groupware.atrz.frm.application.service.AtrzFrmCommandService;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmDelRequest;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 결재 양식 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz/frm")
@RequiredArgsConstructor
public class AtrzFrmCommandController {
	/***
	 * 결재 양식 어플리케이션 Command 서비스 클래스
	 */
	private final AtrzFrmCommandService atrzFrmCommandService;

	/***
	 * 결재 양식 등록/수정
	 * 
	 * @param dto           : 결재 양식 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAtrzFrm(@RequestBody @Validated AtrzFrmUpsertRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtrzFrmUpsertCommand commandDTO = dto.toCommand();

		atrzFrmCommandService.upsertAtrzFrm(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 결재 양식 삭제
	 * 
	 * @param dto           : 결재 양식 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delAtrzFrm(@ModelAttribute @Validated AtrzFrmDelRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtrzFrmDelCommand commandDTO = dto.toCommand();

		atrzFrmCommandService.delAtrzFrm(commandDTO);

		return "SUCCESS_0000";
	}
}