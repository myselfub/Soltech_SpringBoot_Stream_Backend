package kr.co.soltech.groupware.schdl.presentation;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.util.ObjectUtils;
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
import kr.co.soltech.groupware.global.service.JwtProvider;
import kr.co.soltech.groupware.schdl.application.dto.SchdlDelCommand;
import kr.co.soltech.groupware.schdl.application.dto.SchdlUpsertCommand;
import kr.co.soltech.groupware.schdl.application.service.SchdlCommandService;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlDelRequest;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlUpsertRequest;
import lombok.RequiredArgsConstructor;

/***
 * 일정 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/schdl")
@RequiredArgsConstructor
public class SchdlCommandController {
	/***
	 * 일정 어플리케이션 Command 서비스 클래스
	 */
	private final SchdlCommandService schdlCommandService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 일정 등록/수정
	 * 
	 * @param dto           일정 등록/수정 정보 ({@link SchdlUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@PutMapping
	@PatchMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertSchdl(@RequestBody @Validated SchdlUpsertRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setUserId(tokenUserId);
		SchdlUpsertCommand commandDTO = dto.toCommand();

		schdlCommandService.upsertSchdl(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 일정 삭제
	 * 
	 * @param dto           일정 삭제 정보 ({@link SchdlUpsertRequest})
	 * @param bindingResult 검증 결과
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delSchdl(@ModelAttribute @Validated SchdlDelRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		SchdlDelCommand commandDTO = dto.toCommand();

		schdlCommandService.delSchdl(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 내 일정 삭제
	 * 
	 * @param dto           일정 삭제 정보 ({@link SchdlDelRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping("/my")
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delMySchdl(@ModelAttribute SchdlDelRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setUserId(tokenUserId);
		SchdlDelCommand commandDTO = dto.toCommand();

		schdlCommandService.delSchdl(commandDTO);

		return "SUCCESS_0000";
	}
}