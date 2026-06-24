package kr.co.soltech.groupware.menu.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.application.repository.MenuQueryRepository;
import kr.co.soltech.groupware.menu.infrastructure.persistence.MenuJpaRepository;
import kr.co.soltech.groupware.menu.presentation.dto.MenuResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메뉴 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class MenuQueryRepositoryImpl implements MenuQueryRepository {
	/***
	 * 메뉴 JPA 통합 레파지토리 인터페이스
	 */
	private final MenuJpaRepository menuJpaRepository;

	/***
	 * 메뉴 목록 조회
	 */
	@Override
	public Page<MenuResponse> srchMenu(MenuSrchQuery dto, Pageable pageable) throws Exception {
		return menuJpaRepository.srchMenu(dto, pageable);
	}

	/***
	 * 메뉴 상세 조회
	 */
	@Override
	public MenuResponse findMenu(MenuFindQuery dto) throws Exception {
		return menuJpaRepository.findMenu(dto);
	}
}