package kr.co.soltech.groupware.authrt.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;
import kr.co.soltech.groupware.authrt.domain.repository.AuthrtCommandRepository;
import kr.co.soltech.groupware.authrt.infrastructure.persistence.AuthrtJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 권한 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AuthrtCommandRepositoryImpl implements AuthrtCommandRepository {
	/***
	 * 권한 JPA 통합 레파지토리 인터페이스
	 */
	private final AuthrtJpaRepository authrtJpaRepository;

	/***
	 * 권한 등록/수정
	 */
	@Override
	public int upsertAuthrt(AuthrtEntity entity) throws Exception {
		return authrtJpaRepository.upsertAuthrt(entity);
	}

	/***
	 * 권한 삭제
	 */
	@Override
	public int delAuthrt(AuthrtEntity entity) throws Exception {
		return authrtJpaRepository.delAuthrt(entity);
	}
}