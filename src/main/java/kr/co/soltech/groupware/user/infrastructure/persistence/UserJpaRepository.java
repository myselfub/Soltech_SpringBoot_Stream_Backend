package kr.co.soltech.groupware.user.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.user.domain.model.UserEntity;

/***
 * 사용자 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface UserJpaRepository
		extends JpaRepository<UserEntity, String>, CustomUserJpaQueryRepository, CustomUserJpaCommandRepository {
}