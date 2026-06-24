package kr.co.soltech.groupware.user.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.user.domain.model.UserEntity;
import kr.co.soltech.groupware.user.domain.repository.UserCommandRepository;
import kr.co.soltech.groupware.user.infrastructure.persistence.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 사용자 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class UserCommandRepositoryImpl implements UserCommandRepository {
	/***
	 * 사용자 JPA 통합 레파지토리 인터페이스
	 */
	private final UserJpaRepository userJpaRepository;

	/***
	 * 사용자 등록/수정
	 */
	@Override
	public int upsertUser(UserEntity entity) throws Exception {
		return userJpaRepository.upsertUser(entity);
	}

	/***
	 * 다중 사용자 등록/수정
	 */
	public int upsertAllUser(List<UserEntity> entityList) throws Exception {
		return userJpaRepository.upsertAllUser(entityList);
	}

	/***
	 * 사용자 삭제
	 */
	@Override
	public int delUser(UserEntity entity) throws Exception {
		return userJpaRepository.delUser(entity);
	}
}