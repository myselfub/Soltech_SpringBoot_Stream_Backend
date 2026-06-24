package kr.co.soltech.groupware.cmmncd.domain.repository;

import java.util.List;

import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;

/***
 * 공통코드 Command 레포지토리 인터페이스
 * <p>
 * Command(CUD) 저장소 호출용
 * </p>
 */
public interface CmmnCdCommandRepository {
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