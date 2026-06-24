package kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;

/***
 * 결재 의견 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface AtrzOpnnJpaRepository extends JpaRepository<AtrzOpnnEntity, String>, CustomAtrzOpnnJpaQueryRepository,
		CustomAtrzOpnnJpaCommandRepository {
}