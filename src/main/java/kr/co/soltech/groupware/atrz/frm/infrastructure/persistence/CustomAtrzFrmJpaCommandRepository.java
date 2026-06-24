package kr.co.soltech.groupware.atrz.frm.infrastructure.persistence;

import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;

/***
 * 결재 양식 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomAtrzFrmJpaCommandRepository {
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