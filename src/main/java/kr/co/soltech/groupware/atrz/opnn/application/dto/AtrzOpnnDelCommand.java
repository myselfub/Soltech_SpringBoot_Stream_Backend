package kr.co.soltech.groupware.atrz.opnn.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 결재 의견 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzOpnnDelCommand(
		/***
		 * 의견 ID
		 */
		String opnnId,

		/***
		 * 등록자 ID
		 */
		String rgtrId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(opnnId) || ObjectUtils.isEmpty(rgtrId);
	}

	/***
	 * 의견 ID 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalidOpnnId() {
		return ObjectUtils.isEmpty(opnnId);
	}

	/***
	 * 등록자 ID 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalidRgtrId() {
		return ObjectUtils.isEmpty(rgtrId);
	}
}