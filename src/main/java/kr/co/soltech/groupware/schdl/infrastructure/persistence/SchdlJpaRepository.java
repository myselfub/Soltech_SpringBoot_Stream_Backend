package kr.co.soltech.groupware.schdl.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;

/***
 * 일정 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface SchdlJpaRepository
		extends JpaRepository<SchdlEntity, String>, CustomSchdlJpaQueryRepository, CustomSchdlJpaCommandRepository {
}