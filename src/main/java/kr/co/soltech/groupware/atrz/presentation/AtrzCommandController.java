package kr.co.soltech.groupware.atrz.presentation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.atrz.application.dto.AtrzDelCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.atrz.application.service.AtrzCommandService;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzDelRequest;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzUpdtSttsRequest;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzUpsertRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import lombok.RequiredArgsConstructor;

/***
 * 결재 Command 컨트롤러 클래스
 */
@RestController
@RequestMapping("/atrz")
@RequiredArgsConstructor
public class AtrzCommandController {
	/***
	 * 결재 어플리케이션 Command 서비스 클래스
	 */
	private final AtrzCommandService atrzCommandService;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 결재 등록/수정
	 * 
	 * @param dto           : 결재 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String upsertAtrz(@RequestPart(name = "datas") AtrzUpsertRequest dto,
			@RequestPart(name = "files", required = false) List<MultipartFile> files, BindingResult bindingResult,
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
		dto.setDrftrId(tokenUserId);
		dto.setSttsSeCode("00000");
		AtrzUpsertCommand commandDTO = null;
		if (!ObjectUtils.isEmpty(files)) {
			commandDTO = dto.toCommand(files);
		} else {
			commandDTO = dto.toCommand();
		}

		atrzCommandService.upsertAtrz(commandDTO);

		return "SUCCESS_0000";

	}

	/***
	 * 결재 삭제
	 * 
	 * @param dto           : 결재 삭제 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@DeleteMapping
	@CustomResponseAPI(status = HttpStatus.NO_CONTENT)
	public String delAtrz(@ModelAttribute @Validated AtrzDelRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setDrftrId(tokenUserId);
		AtrzDelCommand commandDTO = dto.toCommand();

		atrzCommandService.delAtrz(commandDTO);

		return "SUCCESS_0000";
	}

	/***
	 * 결재 상태 수정
	 * 
	 * @param dto           : 결재 등록/수정 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @param request       : HttpServletRequest
	 * @return 성공/에러
	 * @throws Exception
	 */
	@PostMapping("/stts")
	@CustomResponseAPI(status = HttpStatus.CREATED)
	public String updtAtrzStts(@RequestBody AtrzUpdtSttsRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setAprvrId(tokenUserId);
		dto.setAtrzDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
		AtrzUpdtSttsCommand commandDTO = dto.toCommand();

		atrzCommandService.updtAtrzStts(commandDTO);

		return "SUCCESS_0000";
	}
}