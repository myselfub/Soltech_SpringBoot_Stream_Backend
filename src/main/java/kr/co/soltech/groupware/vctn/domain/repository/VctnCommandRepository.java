package kr.co.soltech.groupware.vctn.domain.repository;

import java.util.List;

import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;

/***
 * 휴가 Command 레포지토리 인터페이스
 */
public interface VctnCommandRepository {
	/***
	 * 휴가 등록/수정
	 * 
	 * @param entity 휴가 엔티티 ({@link VctnEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertVctn(VctnEntity entity) throws Exception;

	/***
	 * 다중 휴가 등록/수정
	 * 
	 * @param entityList 휴가 엔티티 목록 ({@link VctnEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllVctn(List<VctnEntity> entityList) throws Exception;

	/***
	 * 휴가 삭제
	 * 
	 * @param entity 휴가 엔티티 ({@link VctnEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delVctn(VctnEntity entity) throws Exception;
}