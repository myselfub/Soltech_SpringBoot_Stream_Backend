package kr.co.soltech.groupware.authrt.infrastructure.persistence;

import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;

/***
 * 권한 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomAuthrtJpaCommandRepository {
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