package kr.co.soltech.groupware.atdc.presentation;

import java.util.List;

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

import kr.co.soltech.groupware.atdc.application.dto.AtdcDelCommand;
import kr.co.soltech.groupware.atdc.application.dto.AtdcUpsertCommand;
import kr.co.soltech.groupware.atdc.application.service.AtdcCommandService;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcDelRequest;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 근태 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atdc")
@RequiredArgsConstructor
public class AtdcCommandController {
	/***
	 * 근태 어플리케이션 Command 서비스 클래스
	 */
	private final AtdcCommandService atdcCommandService;

	/***
	 * 근태 등록/수정
	 * 
	 * @param dto           : 근태 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAtdc(@RequestBody @Validated AtdcUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtdcUpsertCommand commandDTO = dto.toCommand();

		atdcCommandService.upsertAtdc(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 근태 등록/수정
	 * 
	 * @param dtoList       : 근태 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllAtdc(@RequestBody @Validated List<AtdcUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<AtdcUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		atdcCommandService.upsertAllAtdc(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 근태 삭제
	 * 
	 * @param dto           : 근태 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delAtdc(@ModelAttribute @Validated AtdcDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtdcDelCommand commandDTO = dto.toCommand();

		atdcCommandService.delAtdc(commandDTO);

		return "SUCCESS_0000";
	}
}