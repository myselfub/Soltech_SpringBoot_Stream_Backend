package kr.co.soltech.groupware.menu.application.dto;

import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.Builder;

/***
 * 메뉴 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record MenuUpsertCommand(
		/***
		 * 메뉴 ID
		 */
		String menuId,

		/***
		 * 메뉴 명
		 */
		String menuNm,

		/***
		 * 메뉴 설명
		 */
		String menuExpln,

		/***
		 * 메뉴 URL
		 */
		String menuUrl,

		/***
		 * 상위 메뉴 ID
		 */
		String upMenuId,

		/***
		 * 메뉴 깊이
		 */
		int menuDpth,

		/***
		 * 메뉴 API 여부
		 */
		YesNoTypeEnum menuApiYn,

		/***
		 * 메뉴 팝업 여부
		 */
		YesNoTypeEnum menuPopupYn,

		/***
		 * 메뉴 사용자정의 값
		 */
		String menuUserDfnVl,

		/***
		 * 메뉴 시작 일자
		 */
		String menuBgngYmd,

		/***
		 * 메뉴 종료 일자
		 */
		String menuEndYmd,

		/***
		 * 메뉴 순번
		 */
		String menuSn) {
}