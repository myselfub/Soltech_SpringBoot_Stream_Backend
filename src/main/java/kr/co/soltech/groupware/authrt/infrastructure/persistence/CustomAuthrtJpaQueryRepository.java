package kr.co.soltech.groupware.authrt.infrastructure.persistence;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtResponse;

/***
 * 권한 커스텀 레파지토리 인터페이스
 */
interface CustomAuthrtJpaQueryRepository {
	/***
	 * 권한 목록 조회
	 * 
	 * @param dto      : 권한 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 권한 목록
	 * @throws Exception
	 */
	public Page<AuthrtResponse> srchAuthrt(AuthrtSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 권한 상세 조회
	 * 
	 * @param dto : 권한 상세 조회 Query DTO 레코드
	 * @return 권한 상세
	 * @throws Exception
	 */
	public AuthrtResponse findAuthrt(AuthrtFindQuery dto) throws Exception;

	/***
	 * 권한별 메뉴 목록 조회
	 * 
	 * @return 권한별 메뉴 목록
	 * @throws Exception
	 */
	public List<Map<String, Object>> srchUrlAuth() throws Exception;

	/***
	 * 사용자 권한 조회
	 * 
	 * @param userId     : 사용자 ID
	 * @param menuUrl    : 메뉴 URL
	 * @param menuMethod : 메뉴 메소드
	 * @return 사용자 권한 상세
	 * @throws Exception
	 */
	public Map<String, String> findUserAuthrt(String userId, String menuUrl, String menuMethod) throws Exception;
}