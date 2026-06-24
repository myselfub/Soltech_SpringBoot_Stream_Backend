package kr.co.soltech.groupware.atrz.frm.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.application.service.AtrzFrmQueryService;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmFindRequest;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmResponse;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 결재 양식 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz/frm")
@RequiredArgsConstructor
public class AtrzFrmQueryController {
	/***
	 * 결재 양식 어플리케이션 Query 서비스 클래스
	 */
	private final AtrzFrmQueryService atrzFrmQueryService;

	/***
	 * 내 결재 양식 목록 조회
	 * 
	 * @param dto           : 결재 양식 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 양식 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Slice<AtrzFrmResponse> srchAtrzFrm(@ModelAttribute @Validated AtrzFrmSrchRequest dto, Pageable pageable,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtrzFrmSrchQuery queryDTO = dto.toQuery();

		return atrzFrmQueryService.srchAtrzFrm(queryDTO, pageable);
	}

	/***
	 * 결재 양식 상세 조회
	 * 
	 * @param dto           : 결재 양식 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 결재 양식 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public AtrzFrmResponse findAtrzFrm(@ModelAttribute @Validated AtrzFrmFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		AtrzFrmFindQuery queryDTO = dto.toQuery();

		return atrzFrmQueryService.findAtrzFrm(queryDTO);
	}
}