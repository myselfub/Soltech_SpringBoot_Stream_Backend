package kr.co.soltech.groupware.authrt.infrastructure;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.application.repository.AuthrtQueryRepository;
import kr.co.soltech.groupware.authrt.infrastructure.persistence.AuthrtJpaRepository;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 권한 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AuthrtQueryRepositoryImpl implements AuthrtQueryRepository {
	/***
	 * 권한 JPA 통합 레파지토리 인터페이스
	 */
	private final AuthrtJpaRepository authrtJpaRepository;

	/***
	 * 권한 목록 조회
	 */
	@Override
	public Page<AuthrtResponse> srchAuthrt(AuthrtSrchQuery dto, Pageable pageable) throws Exception {
		return authrtJpaRepository.srchAuthrt(dto, pageable);
	}

	/***
	 * 권한 상세 조회
	 */
	@Override
	public AuthrtResponse findAuthrt(AuthrtFindQuery dto) throws Exception {
		return authrtJpaRepository.findAuthrt(dto);
	}

	/***
	 * 권한별 메뉴 조회
	 */
	@Override
	public List<Map<String, Object>> srchUrlAuth() throws Exception {
		return authrtJpaRepository.srchUrlAuth();
	}

	/***
	 * 사용자 권한 조회
	 */
	@Override
	public Map<String, String> findUserAuthrt(String userId, String menuUrl, String menuMethod) throws Exception {
		return authrtJpaRepository.findUserAuthrt(userId, menuUrl, menuMethod);
	}
}