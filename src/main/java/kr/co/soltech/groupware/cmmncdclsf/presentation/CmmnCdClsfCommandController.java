package kr.co.soltech.groupware.cmmncdclsf.presentation;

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

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfDelCommand;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfUpsertCommand;
import kr.co.soltech.groupware.cmmncdclsf.application.service.CmmnCdClsfCommandService;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfDelRequest;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 분류 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/cmmn-cd-clsf")
@RequiredArgsConstructor
public class CmmnCdClsfCommandController {
	/***
	 * 공통코드 분류 어플리케이션 Query 서비스 클래스
	 */
	private final CmmnCdClsfCommandService cmmnCdClsfCommandService;

	/***
	 * 공통코드 분류 등록/수정
	 * 
	 * @param dto           : 공통코드 분류 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertCmmnCdClsf(@RequestBody @Validated CmmnCdClsfUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdClsfUpsertCommand commandDTO = dto.toCommand();

		cmmnCdClsfCommandService.upsertCmmnCdClsf(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 공통코드 분류 삭제
	 * 
	 * @param dto           : 공통코드 분류 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delCmmnCdClsf(@ModelAttribute @Validated CmmnCdClsfDelRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdClsfDelCommand commandDTO = dto.toCommand();

		cmmnCdClsfCommandService.delCmmnCdClsf(commandDTO);

		return "SUCCESS_0000";
	}
}