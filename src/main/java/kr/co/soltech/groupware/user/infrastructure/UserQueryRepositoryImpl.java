package kr.co.soltech.groupware.user.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.application.repository.UserQueryRepository;
import kr.co.soltech.groupware.user.infrastructure.persistence.UserJpaRepository;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 사용자 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class UserQueryRepositoryImpl implements UserQueryRepository {
	/***
	 * 사용자 JPA 통합 레파지토리 인터페이스
	 */
	private final UserJpaRepository userJpaRepository;

	/***
	 * 사용자 목록 조회
	 */
	@Override
	public Page<UserResponse> srchUser(UserSrchQuery dto, Pageable pageable) throws Exception {
		return userJpaRepository.srchUser(dto, pageable);
	}

	/***
	 * 사용자 상세 조회
	 */
	@Override
	public UserResponse findUser(UserFindQuery dto) throws Exception {
		return userJpaRepository.findUser(dto);
	}

	/***
	 * 사용자 상세 조회
	 */
	@Override
	public UserLoginResponse loginUser(UserFindQuery dto) throws Exception {
		return userJpaRepository.loginUser(dto);
	}

	/***
	 * 사용자 존재 유무 확인
	 */
	public boolean existsById(UserFindQuery dto) throws Exception {
		return userJpaRepository.existsById(dto.userId());
	}
}