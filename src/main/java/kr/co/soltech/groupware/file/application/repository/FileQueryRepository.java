package kr.co.soltech.groupware.file.application.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.presentation.dto.FileResponse;

/***
 * 파일 Query 레포지토리 인터페이스
 */
public interface FileQueryRepository {
	/***
	 * 파일 목록 조회
	 * 
	 * @param dto      : 파일 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 파일 목록
	 * @throws Exception
	 */
	public Page<FileResponse> srchFile(FileSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 파일 상세 조회
	 * 
	 * @param dto : 파일 상세 조회 Query DTO 레코드
	 * @return 파일 상세
	 * @throws Exception
	 */
	public FileResponse findFile(FileFindQuery dto) throws Exception;
}