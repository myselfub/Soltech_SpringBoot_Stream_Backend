package kr.co.soltech.groupware.cmmncdclsf.domain.repository;

import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;

/***
 * 공통코드 분류 Command 레포지토리 인터페이스
 */
public interface CmmnCdClsfCommandRepository {
	/***
	 * 공통코드 분류 등록/수정
	 * 
	 * @param entity : 공통코드 분류 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception;

	/***
	 * 공통코드 분류 삭제
	 * 
	 * @param entity : 공통코드 분류 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception;
}