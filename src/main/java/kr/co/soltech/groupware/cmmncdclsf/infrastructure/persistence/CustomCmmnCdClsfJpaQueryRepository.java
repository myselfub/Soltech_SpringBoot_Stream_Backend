package kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfResponse;

/***
 * 공통코드 분류 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomCmmnCdClsfJpaQueryRepository {
	/***
	 * 공통코드 분류 목록 조회
	 * 
	 * @param dto      : 공통코드 분류 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 공통코드 분류 목록
	 * @throws Exception
	 */
	public Page<CmmnCdClsfResponse> srchCmmnCdClsf(CmmnCdClsfSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 공통코드 분류 상세 조회
	 * 
	 * @param dto      : 공통코드 분류 상세 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 공통코드 분류 상세
	 * @throws Exception
	 */
	public CmmnCdClsfResponse findCmmnCdClsf(CmmnCdClsfFindQuery dto) throws Exception;
}