package kr.co.soltech.groupware.atdc.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import kr.co.soltech.groupware.atdc.domain.model.AtdcId;

/***
 * 근태 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface AtdcJpaRepository
		extends JpaRepository<AtdcEntity, AtdcId>, CustomAtdcJpaQueryRepository, CustomAtdcJpaCommandRepository {
}