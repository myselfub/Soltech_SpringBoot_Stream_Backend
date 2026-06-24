package kr.co.soltech.groupware.user.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserResponse;

/***
 * 사용자 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomUserJpaQueryRepository {
	/***
	 * 사용자 목록 조회
	 * 
	 * @param dto      사용자 목록 조회 조건 ({@link UserSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 사용자 목록 ({@link UserResponse})
	 * @throws Exception
	 */
	public Page<UserResponse> srchUser(UserSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 사용자 상세 조회
	 * 
	 * @param dto 사용자 상세 조회 조건 ({@link UserFindQuery})
	 * @return 사용자 상세 ({@link UserResponse})
	 * @throws Exception
	 */
	public UserResponse findUser(UserFindQuery dto) throws Exception;

	/***
	 * 사용자 로그인
	 * 
	 * @param dto 사용자 상세 조회 조건 ({@link UserFindQuery})
	 * @return 사용자 로그인 정보 ({@link UserLoginResponse})
	 * @throws Exception
	 */
	public UserLoginResponse loginUser(UserFindQuery dto) throws Exception;

	/***
	 * 사용자 존재 유무 확인
	 * 
	 * @param dto 사용자 상세 조회 조건 ({@link UserFindQuery})
	 * @return 존재 유무
	 * @throws Exception
	 */
	public boolean existsById(UserFindQuery dto) throws Exception;
}