package kr.co.soltech.groupware.authrt.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 권한 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AuthrtFindQuery(
		/***
		 * 권한 구분 코드
		 */
		String authrtSeCd,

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
		return ObjectUtils.isEmpty(authrtSeCd) || ObjectUtils.isEmpty(menuId);
	}
}