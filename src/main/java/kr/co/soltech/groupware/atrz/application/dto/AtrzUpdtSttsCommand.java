package kr.co.soltech.groupware.atrz.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 결재 상태 수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzUpdtSttsCommand(
		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 결재자 ID
		 */
		String aprvrId,

		/***
		 * 결재 일시
		 */
		String atrzDt,

		/***
		 * 결재 상태 구분 코드
		 */
		String atrzSttsSeCd,

		/***
		 * 수정 일시
		 */
		String mdfcnDt,

		/***
		 * 수정자 ID
		 */
		String mdfrId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(docNo) || !docNo.matches("^\\d{4}-\\d{4}$") || ObjectUtils.isEmpty(aprvrId)
				|| ObjectUtils.isEmpty(atrzDt) || ObjectUtils.isEmpty(atrzSttsSeCd);
	}
}