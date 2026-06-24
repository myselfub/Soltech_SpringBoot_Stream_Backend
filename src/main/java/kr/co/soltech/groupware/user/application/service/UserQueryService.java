package kr.co.soltech.groupware.user.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.model.CustomUserDetails;
import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.application.repository.UserQueryRepository;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 사용자 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryService implements UserDetailsService {
	/***
	 * 사용자 Query 레포지토리 인터페이스
	 */
	private final UserQueryRepository userQueryRepository;

	/***
	 * 사용자 목록 조회
	 * 
	 * @param dto      사용자 목록 조회 조건 ({@link UserSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 사용자 목록 ({@link UserResponse})
	 * @throws Exception
	 */
	public Page<UserResponse> srchUser(UserSrchQuery dto, Pageable pageable) throws Exception {
		Page<UserResponse> result = userQueryRepository.srchUser(dto, pageable);
		result.stream().forEach(UserResponse::serialize);

		return result;
	}

	/***
	 * 사용자 상세 조회
	 * 
	 * @param dto 사용자 상세 조회 조건 ({@link UserFindQuery})
	 * @return 사용자 상세 ({@link UserResponse})
	 * @throws Exception
	 */
	public UserResponse findUser(UserFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		UserResponse result = userQueryRepository.findUser(dto);
		result.serialize();

		return result;
	}

	/***
	 * 사용자 존재 유무 확인
	 * 
	 * @param dto 사용자 상세 조회 조건 ({@link UserFindQuery})
	 * @return 존재 유무
	 * @throws Exception
	 */
	public boolean existsById(UserFindQuery dto) throws Exception {
		return userQueryRepository.existsById(dto);
	}

	/***
	 * 사용자 존재 유무 확인
	 * 
	 * @param userId 사용자 ID
	 * @return 존재 유무
	 * @throws Exception
	 */
	@Override
	public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
		UserFindQuery queryDTO = UserFindQuery.builder().userId(userId).build();
		UserLoginResponse responseDTO = null;
		try {
			responseDTO = userQueryRepository.loginUser(queryDTO);
		} catch (Exception e) {
			throw new UsernameNotFoundException("User not found");
		}
		if (ObjectUtils.isEmpty(responseDTO)) {
			throw new UsernameNotFoundException("User not found");
		}

		return new CustomUserDetails(responseDTO);
	}
}