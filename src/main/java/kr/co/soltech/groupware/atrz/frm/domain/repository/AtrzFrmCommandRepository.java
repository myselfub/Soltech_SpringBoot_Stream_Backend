package kr.co.soltech.groupware.atrz.frm.domain.repository;

import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;

/***
 * 결재 양식 Command 레포지토리 인터페이스
 */
public interface AtrzFrmCommandRepository {
	/***
	 * 결재 양식 등록/수정
	 * 
	 * @param entity : 결재 양식 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAtrzFrm(AtrzFrmEntity entity) throws Exception;

	/***
	 * 결재 양식 삭제
	 * 
	 * @param entity : 결재 양식 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delAtrzFrm(AtrzFrmEntity entity) throws Exception;
}