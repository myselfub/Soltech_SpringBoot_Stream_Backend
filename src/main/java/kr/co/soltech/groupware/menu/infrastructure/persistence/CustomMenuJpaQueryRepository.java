package kr.co.soltech.groupware.menu.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.presentation.dto.MenuResponse;

/***
 * 메뉴 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomMenuJpaQueryRepository {
	/***
	 * 메뉴 목록 조회
	 * 
	 * @param dto      : 메뉴 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 메뉴 목록
	 * @throws Exception
	 */
	public Page<MenuResponse> srchMenu(MenuSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 메뉴 상세 조회
	 * 
	 * @param dto : 메뉴 상세 조회 Query DTO 레코드
	 * @return 메뉴 상세
	 * @throws Exception
	 */
	public MenuResponse findMenu(MenuFindQuery dto) throws Exception;
}