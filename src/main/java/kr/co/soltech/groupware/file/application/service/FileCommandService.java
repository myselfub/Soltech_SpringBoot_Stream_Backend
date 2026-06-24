package kr.co.soltech.groupware.file.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.file.application.FileMapper;
import kr.co.soltech.groupware.file.application.dto.FileDelCommand;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.file.domain.model.FileEntity;
import kr.co.soltech.groupware.file.domain.repository.FileCommandRepository;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 파일 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class FileCommandService {
	/***
	 * 파일 Command 레포지토리 인터페이스
	 */
	private final FileCommandRepository fileCommandRepository;

	/***
	 * 파일 매퍼 클래스
	 */
	private final FileMapper fileMapper;

	/***
	 * 파일 등록/수정
	 * 
	 * @param dto : 파일 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "fileCnt", allEntries = true)
	public int upsertFile(FileUpsertCommand dto) throws Exception {
		FileEntity entity = fileMapper.of(dto);
		entity.prePersist();

		int updatedRows = fileCommandRepository.upsertFile(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 파일 등록/수정
	 * 
	 * @param dtoList : 파일 등록/수정 Command DTO 레코드 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "fileCnt", allEntries = true)
	public int upsertAllFile(List<FileUpsertCommand> dtoList) throws Exception {
		List<FileEntity> entityList = dtoList.stream().map(dto -> {
			FileEntity entity = fileMapper.of(dto);
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = fileCommandRepository.upsertAllFile(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 파일 삭제
	 * 
	 * @param dto : 파일 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "fileCnt", allEntries = true)
	public int delFile(FileDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		FileEntity entity = fileMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = fileCommandRepository.delFile(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}