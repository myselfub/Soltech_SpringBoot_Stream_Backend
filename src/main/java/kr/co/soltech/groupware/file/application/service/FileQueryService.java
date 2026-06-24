package kr.co.soltech.groupware.file.application.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.file.application.dto.FileDownloadQuery;
import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.application.repository.FileQueryRepository;
import kr.co.soltech.groupware.file.presentation.dto.FileResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 파일 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FileQueryService {
	/***
	 * 파일 Query 레포지토리 인터페이스
	 */
	private final FileQueryRepository fileQueryRepository;

	/***
	 * 파일 목록 조회
	 * 
	 * @param dto      : 파일 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 파일 목록
	 * @throws Exception
	 */
	public Page<FileResponse> srchFile(FileSrchQuery dto, Pageable pageable) throws Exception {
		Page<FileResponse> result = fileQueryRepository.srchFile(dto, pageable);
		result.stream().forEach(FileResponse::serialize);

		return result;
	}

	/***
	 * 파일 상세 조회
	 * 
	 * @param dto : 파일 상세 조회 Query DTO 레코드
	 * @return 파일 상세
	 * @throws Exception
	 */
	public FileResponse findFile(FileFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		FileResponse result = fileQueryRepository.findFile(dto);
		result.serialize();

		return result;
	}

	/***
	 * 파일 다운로드
	 * 
	 * @param dto : 파일 Download Query DTO 레코드
	 * @return 파일
	 * @throws Exception
	 */
	public File dwnldFile(FileDownloadQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", "fileId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		Path filePath = Paths.get(dto.filePath()).normalize();
		File file = filePath.toFile();

		if (!file.exists() || !file.canRead()) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.INTERNAL_SERVER_ERROR.value(),
					new FileNotFoundException("File not found Error"));
		}

		return file;
	}
}