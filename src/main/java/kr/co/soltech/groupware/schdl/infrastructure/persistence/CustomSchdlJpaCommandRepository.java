package kr.co.soltech.groupware.schdl.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;

/***
 * 일정 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomSchdlJpaCommandRepository {
	/***
	 * 일정 등록/수정
	 * 
	 * @param entity 일정 엔티티 ({@link SchdlEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertSchdl(SchdlEntity entity) throws Exception;

	/***
	 * 다중 일정 등록/수정
	 * 
	 * @param entityList 일정 엔티티 ({@link SchdlEntity}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllSchdl(List<SchdlEntity> entityList) throws Exception;

	/***
	 * 일정 삭제
	 * 
	 * @param entity 일정 엔티티 ({@link SchdlEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delSchdl(SchdlEntity entity) throws Exception;
}