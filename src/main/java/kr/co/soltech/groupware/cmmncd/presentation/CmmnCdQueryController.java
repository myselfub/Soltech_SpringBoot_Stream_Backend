package kr.co.soltech.groupware.cmmncd.presentation;

import java.util.List;
import java.util.Map;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.service.CmmnCdQueryService;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdFindRequest;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdResponse;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/cmmn-cd")
@RequiredArgsConstructor
public class CmmnCdQueryController {
	/***
	 * 공통코드 어플리케이션 Command 서비스 클래스
	 */
	private final CmmnCdQueryService cmmnCdQueryService;

	/***
	 * 공통코드 목록 조회
	 * 
	 * @param dto           공통코드 목록 조회 조건 ({@link CmmnCdSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @return 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI(status = HttpStatus.OK)
	public Page<CmmnCdResponse> srchCmmnCd(@ModelAttribute @Validated CmmnCdSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdSrchQuery queryDTO = dto.toQuery();

		return cmmnCdQueryService.srchCmmnCd(queryDTO, pageable);
	}

	/***
	 * 공통코드 상세 조회
	 * 
	 * @param dto           공통코드 상세 조회 조건 ({@link CmmnCdFindRequest})
	 * @param bindingResult 검증 결과
	 * @return 공통코드 상세 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public CmmnCdResponse findCmmnCd(@ModelAttribute @Validated CmmnCdFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdFindQuery queryDTO = dto.toQuery();

		return cmmnCdQueryService.findCmmnCd(queryDTO);
	}

	/***
	 * 사용자용 공통코드 목록 조회
	 * 
	 * @param cmmnCdClsfUserDfnVl1 공통코드 분류 사용자정의 값1
	 * @return 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	@GetMapping("/cd/{cmmnCdClsfUserDfnVl1}/")
	@CustomResponseAPI(status = HttpStatus.OK)
	public List<CmmnCdResponse> srchUserCmmnCd(@PathVariable(name = "cmmnCdClsfUserDfnVl1") String cmmnCdClsfUserDfnVl1)
			throws Exception {
		if (ObjectUtils.isEmpty(cmmnCdClsfUserDfnVl1)) {
			throw CustomExceptionDTO.of("cmmnCdClsfUserDfnVl1", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		return cmmnCdQueryService.srchUserCmmnCd(cmmnCdClsfUserDfnVl1);
	}

	/***
	 * 조직도용 공통코드(부서) 목록 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchRequest})
	 * @return 공통코드 목록
	 * @throws Exception
	 */
	@GetMapping("/cd/ognz-chrt-dept")
	@CustomResponseAPI(status = HttpStatus.OK)
	public List<Map<String, Object>> srchOgnzChrtDept(@ModelAttribute @Validated CmmnCdSrchRequest dto,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		CmmnCdSrchQuery queryDTO = dto.toQuery();

		return cmmnCdQueryService.srchOgnzChrtDept(queryDTO);
	}
}