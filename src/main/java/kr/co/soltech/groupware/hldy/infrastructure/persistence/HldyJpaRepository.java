package kr.co.soltech.groupware.hldy.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;
import kr.co.soltech.groupware.hldy.domain.model.HldyId;

/***
 * 휴일 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface HldyJpaRepository
		extends JpaRepository<HldyEntity, HldyId>, CustomHldyJpaQueryRepository, CustomHldyJpaCommandRepository {
}