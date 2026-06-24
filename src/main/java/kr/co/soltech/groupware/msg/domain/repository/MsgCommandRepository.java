package kr.co.soltech.groupware.msg.domain.repository;

import java.util.List;

import kr.co.soltech.groupware.msg.domain.model.MsgEntity;

/***
 * 메세지 Command 레포지토리 인터페이스
 */
public interface MsgCommandRepository {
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