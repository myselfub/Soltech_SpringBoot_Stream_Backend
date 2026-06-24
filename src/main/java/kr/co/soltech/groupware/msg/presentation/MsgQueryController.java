package kr.co.soltech.groupware.msg.presentation;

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

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.application.service.MsgQueryService;
import kr.co.soltech.groupware.msg.presentation.dto.MsgFindRequest;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;
import kr.co.soltech.groupware.msg.presentation.dto.MsgSrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 메세지 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/msg")
@RequiredArgsConstructor
public class MsgQueryController {
	/***
	 * 메세지 어플리케이션 Query 서비스 클래스
	 */
	private final MsgQueryService msgQueryService;

	/***
	 * 메세지 목록 조회
	 * 
	 * @param dto           : 메세지 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 메세지 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<MsgResponse> srchMsg(@ModelAttribute @Validated MsgSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MsgSrchQuery queryDTO = dto.toQuery();

		return msgQueryService.srchMsg(queryDTO, pageable);
	}

	/***
	 * 메세지 상세 조회
	 * 
	 * @param dto           : 메세지 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 메세지 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public MsgResponse findMsg(@ModelAttribute @Validated MsgFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		MsgFindQuery queryDTO = dto.toQuery();

		return msgQueryService.findMsg(queryDTO);
	}
}