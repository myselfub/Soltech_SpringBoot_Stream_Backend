package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;

/***
 * 결재 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface AtrzJpaRepository
		extends JpaRepository<AtrzEntity, String>, CustomAtrzJpaQueryRepository, CustomAtrzJpaCommandRepository {
}