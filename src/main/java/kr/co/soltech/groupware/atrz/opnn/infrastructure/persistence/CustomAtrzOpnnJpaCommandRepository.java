package kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence;

import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;

/***
 * 결재 의견 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomAtrzOpnnJpaCommandRepository {
	/***
	 * 결재 의견 등록/수정
	 * 
	 * @param entity : 결재 의견 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAtrzOpnn(AtrzOpnnEntity entity) throws Exception;

	/***
	 * 결재 의견 삭제
	 * 
	 * @param entity : 결재 의견 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delAtrzOpnn(AtrzOpnnEntity entity) throws Exception;
}