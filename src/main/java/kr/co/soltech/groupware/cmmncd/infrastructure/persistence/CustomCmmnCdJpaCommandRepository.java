package kr.co.soltech.groupware.cmmncd.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;

/***
 * 공통코드 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomCmmnCdJpaCommandRepository {
	/***
	 * 공통코드 등록/수정
	 * 
	 * @param entity 공통코드 엔티티 ({@link CmmnCdEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertCmmnCd(CmmnCdEntity entity) throws Exception;

	/***
	 * 다중 공통코드 등록/수정
	 * 
	 * @param entityList 공통코드 엔티티 ({@link CmmnCdEntity}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllCmmnCd(List<CmmnCdEntity> entityList) throws Exception;

	/***
	 * 공통코드 삭제
	 * 
	 * @param entity 공통코드 엔티티 ({@link CmmnCdEntity})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delCmmnCd(CmmnCdEntity entity) throws Exception;
}