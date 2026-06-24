package kr.co.soltech.groupware.cmmncd.presentation;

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

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdDelCommand;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdUpsertCommand;
import kr.co.soltech.groupware.cmmncd.application.service.CmmnCdCommandService;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdDelRequest;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/cmmn-cd")
@RequiredArgsConstructor
public class CmmnCdCommandController {
	/***
	 * 공통코드 어플리케이션 Command 서비스 클래스
	 */
	private final CmmnCdCommandService cmmnCdCommandService;

	/***
	 * 공통코드 등록/수정
	 * 
	 * @param dto           공통코드 등록/수정 정보 ({@link CmmnCdUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertCmmnCd(@RequestBody @Validated CmmnCdUpsertRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdUpsertCommand commandDTO = dto.toCommand();

		cmmnCdCommandService.upsertCmmnCd(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 다중 공통코드 등록/수정
	 * 
	 * @param dtoList       공통코드 등록/수정 정보 ({@link CmmnCdUpsertRequest}) 목록
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/all")
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAllCmmnCd(@RequestBody @Validated List<CmmnCdUpsertRequest> dtoList,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		List<CmmnCdUpsertCommand> commandDTOList = dtoList.stream().map(dto -> {
			dto.deserialize();
			return dto.toCommand();
		}).toList();

		cmmnCdCommandService.upsertAllCmmnCd(commandDTOList);

		return "SUCCESS_0000";
	}

	/***
	 * 공통코드 삭제
	 * 
	 * @param dto           공통코드 삭제 정보 ({@link CmmnCdDelRequest})
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delCmmnCd(@ModelAttribute @Validated CmmnCdDelRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdDelCommand commandDTO = dto.toCommand();

		cmmnCdCommandService.delCmmnCd(commandDTO);

		return "SUCCESS_0000";
	}
}