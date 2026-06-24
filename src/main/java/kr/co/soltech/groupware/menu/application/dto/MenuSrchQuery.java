package kr.co.soltech.groupware.menu.application.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.Builder;

/***
 * 메뉴 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record MenuSrchQuery(
		/***
		 * 메뉴 ID
		 */
		String menuId,

		/***
		 * 메뉴 명
		 */
		String menuNm,

		/***
		 * 메뉴 URL
		 */
		String menuUrl,

		/***
		 * 메뉴 API 여부
		 */
		@Enumerated(EnumType.STRING)
		YesNoTypeEnum menuApiYn,

		/***
		 * 메뉴 팝업 여부
		 */
		@Enumerated(EnumType.STRING)
		YesNoTypeEnum menuPopupYn) {
}