package kr.co.soltech.groupware.menu.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.menu.domain.model.MenuEntity;

/***
 * 메뉴 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface MenuJpaRepository
		extends JpaRepository<MenuEntity, String>, CustomMenuJpaQueryRepository, CustomMenuJpaCommandRepository {
}