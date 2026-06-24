package kr.co.soltech.groupware.authrt.application.dto;

import lombok.Builder;

/***
 * 권한 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AuthrtUpsertCommand(
		/***
		 * 권한 구분 코드
		 */
		String authrtSeCd,

		/***
		 * 메뉴 ID
		 */
		String menuId,

		/***
		 * 권한 시작 일자
		 */
		String authrtBgngYmd,

		/***
		 * 권한 종료 일자
		 */
		String authrtEndYmd,

		/***
		 * 메소드 리스트
		 */
		String mthdList) {
}