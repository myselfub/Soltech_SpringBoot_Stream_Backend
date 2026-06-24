package kr.co.soltech.groupware.user.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 사용자 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record UserFindQuery(
		/***
		 * 사용자 ID
		 */
		String userId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(userId);
	}
}