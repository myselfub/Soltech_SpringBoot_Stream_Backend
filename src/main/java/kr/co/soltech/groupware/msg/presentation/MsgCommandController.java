package kr.co.soltech.groupware.msg.presentation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import kr.co.soltech.groupware.msg.application.dto.MsgDelCommand;
import kr.co.soltech.groupware.msg.application.dto.MsgUpsertCommand;
import kr.co.soltech.groupware.msg.application.service.MsgCommandService;
import kr.co.soltech.groupware.msg.presentation.dto.MsgDelRequest;
import kr.co.soltech.groupware.msg.presentation.dto.MsgUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 메세지 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/msg")
@RequiredArgsConstructor
public class MsgCommandController {
	/***
	 * 메세지 어플리케이션 Command 서비스 클래스
	 */
	private final MsgCommandService msgCommandService;

	/***
	 * 메세지 등록/수정
	 * 
	 * @param dto           : 메세지 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertMsg(@RequestBody @Validated MsgUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MsgUpsertCommand commandDTO = dto.toCommand();
		msgCommandService.upsertMsg(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 메세지 등록/수정
	 * 
	 * @param dtoList       : 메세지 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllMsg(@RequestBody @Validated List<MsgUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<MsgUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		msgCommandService.upsertAllMsg(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 메세지 삭제
	 * 
	 * @param dto           : 메세지 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delMsg(@ModelAttribute @Validated MsgDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			List<Map<String, String>> errorMsgList = new ArrayList<Map<String, String>>();
			bindingResult.getFieldErrors().forEach(err -> {
				Map<String, String> messages = new HashMap<String, String>();
				messages.put("message", err.getDefaultMessage());
				messages.put("{field}", err.getField());
				errorMsgList.add(messages);
			});
			throw new CustomExceptionDTO(errorMsgList, HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MsgDelCommand commandDTO = dto.toCommand();

		msgCommandService.delMsg(commandDTO);

		return "SUCCESS_0000";
	}
}