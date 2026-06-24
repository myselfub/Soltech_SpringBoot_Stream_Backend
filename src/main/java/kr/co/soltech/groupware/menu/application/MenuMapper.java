package kr.co.soltech.groupware.menu.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.menu.application.dto.MenuDelCommand;
import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuUpsertCommand;
import kr.co.soltech.groupware.menu.domain.model.MenuEntity;

/***
 * 메뉴 매퍼 클래스
 */
@Component
public class MenuMapper {
	/***
	 * {@link MenuSrchQuery} to {@link MenuEntity}
	 * 
	 * @param dto : 메뉴 목록 조회 Query DTO 레코드
	 * @return 메뉴 엔티티 클래스
	 */
	public MenuEntity of(MenuSrchQuery dto) {
		return MenuEntity.builder().menuId(dto.menuId()).menuNm(dto.menuNm()).menuUrl(dto.menuUrl())
				.menuApiYn(dto.menuApiYn()).menuPopupYn(dto.menuPopupYn()).build();
	}

	/***
	 * {@link MenuFindQuery} to {@link MenuEntity}
	 * 
	 * @param dto : 메뉴 상세 조회 Query DTO 레코드
	 * @return 메뉴 엔티티 클래스
	 */
	public MenuEntity of(MenuFindQuery dto) {
		return MenuEntity.builder().menuId(dto.menuId()).build();
	}

	/***
	 * {@link MenuUpsertCommand} to {@link MenuEntity}
	 * 
	 * @param dto : 메뉴 등록/수정 Command DTO 레코드
	 * @return 메뉴 엔티티 클래스
	 */
	public MenuEntity of(MenuUpsertCommand dto) {
		return MenuEntity.builder().menuId(dto.menuId()).menuNm(dto.menuNm()).menuExpln(dto.menuExpln())
				.menuUrl(dto.menuUrl()).upMenuId(dto.upMenuId()).menuDpth(dto.menuDpth()).menuApiYn(dto.menuApiYn())
				.menuPopupYn(dto.menuPopupYn()).menuUserDfnVl(dto.menuUserDfnVl()).menuBgngYmd(dto.menuBgngYmd())
				.menuEndYmd(dto.menuEndYmd()).menuSn(dto.menuSn()).build();
	}

	/***
	 * {@link MenuDelCommand} to {@link MenuEntity}
	 * 
	 * @param dto : 메뉴 삭제 Command DTO 레코드
	 * @return 메뉴 엔티티 클래스
	 */
	public MenuEntity of(MenuDelCommand dto) {
		return MenuEntity.builder().menuId(dto.menuId()).build();
	}
}