package kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence;

import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;

/***
 * 공통코드 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomCmmnCdClsfJpaCommandRepository {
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