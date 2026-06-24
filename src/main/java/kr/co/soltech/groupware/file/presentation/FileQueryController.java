package kr.co.soltech.groupware.file.presentation;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.file.application.dto.FileDownloadQuery;
import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.application.service.FileQueryService;
import kr.co.soltech.groupware.file.presentation.dto.FileFindRequest;
import kr.co.soltech.groupware.file.presentation.dto.FileResponse;
import kr.co.soltech.groupware.file.presentation.dto.FileSrchRequest;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import lombok.RequiredArgsConstructor;

/***
 * 파일 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileQueryController {
	/***
	 * 파일 어플리케이션 Query 서비스 클래스
	 */
	private final FileQueryService fileQueryService;

	/***
	 * 파일 목록 조회
	 * 
	 * @param dto           : 파일 목록 조회 Request DTO 클래스
	 * @param pageable      : 페이징 정보
	 * @param bindingResult : 검증 결과
	 * @return 파일 목록
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<FileResponse> srchFile(@ModelAttribute @Validated FileSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		FileSrchQuery queryDTO = dto.toQuery();

		return fileQueryService.srchFile(queryDTO, pageable);
	}

	/***
	 * 파일 상세 조회
	 * 
	 * @param dto           : 파일 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 파일 상세
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public FileResponse findFile(@ModelAttribute @Validated FileFindRequest dto, BindingResult bindingResult)
			throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		FileFindQuery queryDTO = dto.toQuery();

		return fileQueryService.findFile(queryDTO);
	}

	/***
	 * 파일 다운로드
	 * 
	 * @param dto           : 파일 상세 조회 Request DTO 클래스
	 * @param bindingResult : 검증 결과
	 * @return 파일 목록
	 * @throws Exception
	 */
	@GetMapping("/dwnld")
	@CustomResponseAPI
	public ResponseEntity<StreamingResponseBody> dwnldFile(@ModelAttribute @Validated FileFindRequest dto,
			BindingResult bindingResult, HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		FileFindQuery queryDTO = dto.toQuery();

		FileResponse responseDTO = fileQueryService.findFile(queryDTO);
		FileDownloadQuery downloadDTO = FileDownloadQuery.of(responseDTO);
		File file = fileQueryService.dwnldFile(downloadDTO);

		String contentDisposition = SoltechUtils.getContentDisposition(request.getHeader("User-Agent"),
				downloadDTO.orgnflNm());

		StreamingResponseBody streamingResponseBody = outputStream -> {
			try (InputStream inputStream = new FileInputStream(file)) {
				byte[] buffer = new byte[10240];
				int bytesRead;
				while ((bytesRead = inputStream.read(buffer)) != -1) {
					outputStream.write(buffer, 0, bytesRead);
				}
			}
		};

		return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM)
				.header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition).body(streamingResponseBody);
	}
}