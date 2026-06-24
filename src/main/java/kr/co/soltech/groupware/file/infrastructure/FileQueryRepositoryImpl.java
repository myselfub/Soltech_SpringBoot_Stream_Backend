package kr.co.soltech.groupware.file.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.application.repository.FileQueryRepository;
import kr.co.soltech.groupware.file.infrastructure.persistence.FileJpaRepository;
import kr.co.soltech.groupware.file.presentation.dto.FileResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 파일 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class FileQueryRepositoryImpl implements FileQueryRepository {
	/***
	 * 파일 JPA 통합 레파지토리 인터페이스
	 */
	private final FileJpaRepository fileJpaRepository;

	/***
	 * 파일 목록 조회
	 */
	@Override
	public Page<FileResponse> srchFile(FileSrchQuery dto, Pageable pageable) throws Exception {
		return fileJpaRepository.srchFile(dto, pageable);
	}

	/***
	 * 파일 상세 조회
	 */
	@Override
	public FileResponse findFile(FileFindQuery dto) throws Exception {
		return fileJpaRepository.findFile(dto);
	}
}