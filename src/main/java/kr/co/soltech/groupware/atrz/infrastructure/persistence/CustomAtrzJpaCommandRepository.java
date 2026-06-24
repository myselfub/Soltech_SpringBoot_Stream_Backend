package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;

/***
 * 결재 커스텀 레파지토리 인터페이스
 */
interface CustomAtrzJpaCommandRepository {
	/***
	 * 결재 등록/수정
	 * 
	 * @param entity : 결재 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAtrz(AtrzEntity entity) throws Exception;

	/***
	 * 결재 삭제
	 * 
	 * @param entity : 결재 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delAtrz(AtrzEntity entity) throws Exception;

	/***
	 * 결재 상태 수정
	 * 
	 * @param dto       : 결재 상태 수정 Command DTO 레코드
	 * @param fieldsKey : 결재/협조 타입
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int updtAtrzStts(AtrzUpdtSttsCommand dto, String fieldsKey) throws Exception;
}