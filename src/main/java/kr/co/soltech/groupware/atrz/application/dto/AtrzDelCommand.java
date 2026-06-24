package kr.co.soltech.groupware.atrz.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 결재 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzDelCommand(
		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 기안자 ID
		 */
		String drftrId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(docNo) || !docNo.matches("^\\d{4}-\\d{4}$") || ObjectUtils.isEmpty(drftrId);
	}
}