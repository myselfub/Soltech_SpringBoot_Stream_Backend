package kr.co.soltech.groupware.cmmncd.application.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdResponse;

/***
 * 공통코드 Query 레포지토리 인터페이스
 * <p>
 * Query(R) 저장소 호출용
 * </p>
 */
public interface CmmnCdQueryRepository {
	/***
	 * 공통코드 목록 조회
	 * 
	 * @param dto      공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public Page<CmmnCdResponse> srchCmmnCd(CmmnCdSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 공통코드 상세 조회
	 * 
	 * @param dto 공통코드 상세 조회 조건 ({@link CmmnCdFindQuery})
	 * @return 공통코드 상세 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public CmmnCdResponse findCmmnCd(CmmnCdFindQuery dto) throws Exception;

	/***
	 * 사용자용 공통코드 목록 조회
	 * 
	 * @param cmmnCdClsfUserDfnVl1 공통코드 분류 사용자정의 값1
	 * @return 사용자용 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public List<CmmnCdResponse> srchUserCmmnCd(String cmmnCdClsfUserDfnVl1) throws Exception;

	/***
	 * 조직도용 공통코드(부서) 목록 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 조직도용 부서코드 목록
	 * @throws Exception
	 */
	public List<Map<String, Object>> srchOgnzChrtDept(CmmnCdSrchQuery dto) throws Exception;

	/***
	 * 도메인별 파일 업로드 확장자 허용 상세 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 도메인별 파일 업로드 확장자 허용 상세 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public CmmnCdResponse srchSupportExtn(CmmnCdSrchQuery dto) throws Exception;

	/***
	 * 결재, 근태, 휴가, 일정 구분코드 맵핑 목록 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 결재, 근태, 휴가, 일정 구분코드 맵핑
	 * @throws Exception
	 */
	public Map<String, Object> srchAtrzMapping(CmmnCdSrchQuery dto) throws Exception;
}