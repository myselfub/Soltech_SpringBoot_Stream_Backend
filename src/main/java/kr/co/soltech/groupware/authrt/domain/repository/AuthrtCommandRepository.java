package kr.co.soltech.groupware.authrt.domain.repository;

import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;

/***
 * 권한 Command 레포지토리 인터페이스
 */
public interface AuthrtCommandRepository {
	/***
	 * 권한 등록/수정
	 * 
	 * @param entity : 권한 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAuthrt(AuthrtEntity entity) throws Exception;

	/***
	 * 권한 삭제
	 * 
	 * @param entity : 권한 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delAuthrt(AuthrtEntity entity) throws Exception;
}