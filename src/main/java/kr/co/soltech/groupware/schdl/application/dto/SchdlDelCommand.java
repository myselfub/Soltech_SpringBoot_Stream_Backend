package kr.co.soltech.groupware.schdl.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 일정 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record SchdlDelCommand(
		/***
		 * 일정 ID
		 */
		String schdlId,

		/***
		 * 일정 사용자 ID
		 */
		String schdlUserId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(schdlId);
	}
}