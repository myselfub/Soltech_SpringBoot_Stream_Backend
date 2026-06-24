package kr.co.soltech.groupware.file.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.file.domain.model.FileEntity;
import kr.co.soltech.groupware.file.domain.repository.FileCommandRepository;
import kr.co.soltech.groupware.file.infrastructure.persistence.FileJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 파일 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class FileCommandRepositoryImpl implements FileCommandRepository {
	/***
	 * 파일 JPA 통합 레파지토리 인터페이스
	 */
	private final FileJpaRepository fileJpaRepository;

	/***
	 * 파일 등록/수정
	 */
	@Override
	public int upsertFile(FileEntity entity) throws Exception {
		return fileJpaRepository.upsertFile(entity);
	}

	/***
	 * 다중 파일 등록/수정
	 */
	public int upsertAllFile(List<FileEntity> entityList) throws Exception {
		return fileJpaRepository.upsertAllFile(entityList);
	}

	/***
	 * 파일 삭제
	 */
	@Override
	public int delFile(FileEntity entity) throws Exception {
		return fileJpaRepository.delFile(entity);
	}
}