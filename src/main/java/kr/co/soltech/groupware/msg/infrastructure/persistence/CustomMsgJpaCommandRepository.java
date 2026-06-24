package kr.co.soltech.groupware.msg.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.msg.domain.model.MsgEntity;

/***
 * 메세지 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomMsgJpaCommandRepository {
	/***
	 * 메세지 등록/수정
	 * 
	 * @param entity : 메세지 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertMsg(MsgEntity entity) throws Exception;

	/***
	 * 다중 메세지 등록/수정
	 * 
	 * @param entityList : 메세지 엔티티 클래스 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllMsg(List<MsgEntity> entityList) throws Exception;

	/***
	 * 메세지 삭제
	 * 
	 * @param entity : 메세지 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delMsg(MsgEntity entity) throws Exception;
}