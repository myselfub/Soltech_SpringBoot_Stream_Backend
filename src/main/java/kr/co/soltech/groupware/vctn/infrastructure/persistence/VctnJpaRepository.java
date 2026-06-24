package kr.co.soltech.groupware.vctn.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import kr.co.soltech.groupware.vctn.domain.model.VctnId;

/***
 * 휴가 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface VctnJpaRepository
		extends JpaRepository<VctnEntity, VctnId>, CustomVctnJpaQueryRepository, CustomVctnJpaCommandRepository {
}