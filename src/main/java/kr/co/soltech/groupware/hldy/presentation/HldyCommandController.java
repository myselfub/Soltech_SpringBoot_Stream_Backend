package kr.co.soltech.groupware.hldy.presentation;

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
import kr.co.soltech.groupware.hldy.application.dto.HldyDelCommand;
import kr.co.soltech.groupware.hldy.application.dto.HldyUpsertCommand;
import kr.co.soltech.groupware.hldy.application.service.HldyCommandService;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyDelRequest;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 휴일 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/hldy")
@RequiredArgsConstructor
public class HldyCommandController {
	/***
	 * 휴일 어플리케이션 Command 서비스 클래스
	 */
	private final HldyCommandService hldyCommandService;

	/***
	 * 휴일 등록/수정
	 * 
	 * @param dto           : 휴일 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertHldy(@RequestBody @Validated HldyUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		HldyUpsertCommand commandDTO = dto.toCommand();
		hldyCommandService.upsertHldy(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 휴일 등록/수정
	 * 
	 * @param dtoList       : 휴일 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllHldy(@RequestBody @Validated List<HldyUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<HldyUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		hldyCommandService.upsertAllHldy(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 휴일 삭제
	 * 
	 * @param dto           : 휴일 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delHldy(@ModelAttribute @Validated HldyDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		HldyDelCommand commandDTO = dto.toCommand();

		hldyCommandService.delHldy(commandDTO);

		return "SUCCESS_0000";
	}
}