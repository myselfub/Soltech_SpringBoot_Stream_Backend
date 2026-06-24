package kr.co.soltech.groupware.hldy.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;

/***
 * 휴일 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomHldyJpaCommandRepository {
	/***
	 * 휴일 등록/수정
	 * 
	 * @param entity : 휴일 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertHldy(HldyEntity entity) throws Exception;

	/***
	 * 다중 휴일 등록/수정
	 * 
	 * @param entityList : 휴일 엔티티 클래스 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllHldy(List<HldyEntity> entityList) throws Exception;

	/***
	 * 휴일 삭제
	 * 
	 * @param entity : 휴일 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delHldy(HldyEntity entity) throws Exception;
}