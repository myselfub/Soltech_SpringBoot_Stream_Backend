package kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;

/***
 * 공통코드 분류 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface CmmnCdClsfJpaRepository extends JpaRepository<CmmnCdClsfEntity, String>,
		CustomCmmnCdClsfJpaQueryRepository, CustomCmmnCdClsfJpaCommandRepository {
}