package kr.co.soltech.groupware.cmmncdclsf.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.service.CmmnCdClsfQueryService;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfFindRequest;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfResponse;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 분류 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/cmmn-cd-clsf")
@RequiredArgsConstructor
public class CmmnCdClsfQueryController {
	/***
	 * 공통코드 분류 어플리케이션 Query 서비스 클래스
	 */
	private final CmmnCdClsfQueryService cmmnCdClsfQueryService;

	/***
	 * 공통코드 분류 목록 조회
	 * 
	 * @param dto           : 공통코드 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 공통코드 분류 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<CmmnCdClsfResponse> srchCmmnCdClsf(@ModelAttribute @Validated CmmnCdClsfSrchRequest dto,
			Pageable pageable, BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdClsfSrchQuery queryDTO = dto.toQuery();

		return cmmnCdClsfQueryService.srchCmmnCdClsf(queryDTO, pageable);
	}

	/***
	 * 공통코드 분류 상세 조회
	 * 
	 * @param dto           : 공통코드 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 공통코드 분류 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public CmmnCdClsfResponse findCmmnCdClsf(@ModelAttribute @Validated CmmnCdClsfFindRequest dto,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdClsfFindQuery queryDTO = dto.toQuery();

		return cmmnCdClsfQueryService.findCmmnCdClsf(queryDTO);
	}
}