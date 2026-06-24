package kr.co.soltech.groupware.user.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 사용자 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record UserDelCommand(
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