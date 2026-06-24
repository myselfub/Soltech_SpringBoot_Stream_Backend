package kr.co.soltech.groupware.user.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.user.domain.model.UserEntity;

/***
 * 사용자 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomUserJpaCommandRepository {
	/***
	 * 사용자 등록/수정
	 * 
	 * @param entity 사용자 엔티티 ({@link UserEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertUser(UserEntity entity) throws Exception;

	/***
	 * 다중 사용자 등록/수정
	 * 
	 * @param entityList 사용자 엔티티 ({@link UserEntity}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllUser(List<UserEntity> entityList) throws Exception;

	/***
	 * 사용자 삭제
	 * 
	 * @param entity 사용자 엔티티 ({@link UserEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delUser(UserEntity entity) throws Exception;
}