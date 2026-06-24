package kr.co.soltech.groupware.file.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.file.domain.model.FileEntity;

/***
 * 파일 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomFileJpaCommandRepository {
	/***
	 * 파일 등록/수정
	 * 
	 * @param entity : 파일 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertFile(FileEntity entity) throws Exception;

	/***
	 * 다중 파일 등록/수정
	 * 
	 * @param entityList : 파일 엔티티 클래스 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllFile(List<FileEntity> entityList) throws Exception;

	/***
	 * 파일 삭제
	 * 
	 * @param entity : 파일 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delFile(FileEntity entity) throws Exception;
}