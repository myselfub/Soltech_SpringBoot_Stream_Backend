package kr.co.soltech.groupware.cmmncd.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;
import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdId;

/***
 * 공통코드 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface CmmnCdJpaRepository extends JpaRepository<CmmnCdEntity, CmmnCdId>, CustomCmmnCdJpaQueryRepository,
		CustomCmmnCdJpaCommandRepository {
}