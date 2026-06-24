package kr.co.soltech.groupware.menu.infrastructure.persistence;

import java.util.List;

import kr.co.soltech.groupware.menu.domain.model.MenuEntity;

/***
 * 메뉴 커스텀 JPA Command 레파지토리 인터페이스
 */
interface CustomMenuJpaCommandRepository {
	/***
	 * 메뉴 등록/수정
	 * 
	 * @param entity : 메뉴 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertMenu(MenuEntity entity) throws Exception;

	/***
	 * 다중 메뉴 등록/수정
	 * 
	 * @param entityList : 메뉴 엔티티 클래스 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int upsertAllMenu(List<MenuEntity> entityList) throws Exception;

	/***
	 * 메뉴 삭제
	 * 
	 * @param entity : 메뉴 엔티티 클래스
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	public int delMenu(MenuEntity entity) throws Exception;
}