package kr.co.soltech.groupware.authrt.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;
import kr.co.soltech.groupware.authrt.domain.model.AuthrtId;

/***
 * 권한 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface AuthrtJpaRepository extends JpaRepository<AuthrtEntity, AuthrtId>, CustomAuthrtJpaQueryRepository,
		CustomAuthrtJpaCommandRepository {
}