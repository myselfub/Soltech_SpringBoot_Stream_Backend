package kr.co.soltech.groupware.menu.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.menu.domain.model.MenuEntity;
import kr.co.soltech.groupware.menu.domain.repository.MenuCommandRepository;
import kr.co.soltech.groupware.menu.infrastructure.persistence.MenuJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메뉴 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class MenuCommandRepositoryImpl implements MenuCommandRepository {
	/***
	 * 메뉴 JPA 통합 레파지토리 인터페이스
	 */
	private final MenuJpaRepository menuJpaRepository;

	/***
	 * 메뉴 등록/수정
	 */
	@Override
	public int upsertMenu(MenuEntity entity) throws Exception {
		return menuJpaRepository.upsertMenu(entity);
	}

	/***
	 * 다중 메뉴 등록/수정
	 */
	public int upsertAllMenu(List<MenuEntity> entityList) throws Exception {
		return menuJpaRepository.upsertAllMenu(entityList);
	}

	/***
	 * 메뉴 삭제
	 */
	@Override
	public int delMenu(MenuEntity entity) throws Exception {
		return menuJpaRepository.delMenu(entity);
	}
}