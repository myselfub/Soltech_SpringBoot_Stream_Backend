package kr.co.soltech.groupware.atdc.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;

/***
 * 근태 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomAtdcJpaCommandRepository {
	/***
	 * 근태 등록/수정
	 * 
	 * @param entity : 근태 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAtdc(AtdcEntity entity) throws Exception;

	/***
	 * 다중 근태 등록/수정
	 * 
	 * @param entityList : 근태 엔티티 클래스 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllAtdc(List<AtdcEntity> entityList) throws Exception;

	/***
	 * 근태 삭제
	 * 
	 * @param entity : 근태 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delAtdc(AtdcEntity entity) throws Exception;
}