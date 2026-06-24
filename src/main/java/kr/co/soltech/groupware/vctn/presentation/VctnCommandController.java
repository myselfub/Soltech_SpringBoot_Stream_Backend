package kr.co.soltech.groupware.vctn.presentation;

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
import kr.co.soltech.groupware.vctn.application.dto.VctnDelCommand;
import kr.co.soltech.groupware.vctn.application.dto.VctnUpsertCommand;
import kr.co.soltech.groupware.vctn.application.service.VctnCommandService;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnDelRequest;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 휴가 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/vctn")
@RequiredArgsConstructor
public class VctnCommandController {
	/***
	 * 휴가 어플리케이션 Command 서비스 클래스
	 */
	private final VctnCommandService vctnCommandService;

	/***
	 * 휴가 등록/수정
	 * 
	 * @param dto           휴가 등록/수정 정보 ({@link VctnUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertVctn(@RequestBody @Validated VctnUpsertRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		VctnUpsertCommand commandDTO = dto.toCommand();

		vctnCommandService.upsertVctn(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 휴가 등록/수정
	 * 
	 * @param dtoList       : 휴가 등록/수정 Request DTO 클래스 목록
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllMsg(@RequestBody @Validated List<VctnUpsertRequest> dtoList, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<VctnUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		vctnCommandService.upsertAllVctn(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 휴가 삭제
	 * 
	 * @param dto           휴가 삭제 정보 ({@link VctnUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delVctn(@ModelAttribute @Validated VctnDelRequest dto, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		VctnDelCommand commandDTO = dto.toCommand();

		vctnCommandService.delVctn(commandDTO);

		return "SUCCESS_0000";
	}
}