package kr.co.soltech.groupware.atrz.frm.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;

/***
 * 결재 양식 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface AtrzFrmJpaRepository extends JpaRepository<AtrzFrmEntity, String>, CustomAtrzFrmJpaQueryRepository,
		CustomAtrzFrmJpaCommandRepository {
}