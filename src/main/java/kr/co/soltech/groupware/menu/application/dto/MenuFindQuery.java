package kr.co.soltech.groupware.menu.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 메뉴 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record MenuFindQuery(
		/***
		 * 메뉴 ID
		 */
		String menuId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(menuId);
	}
}