package kr.co.soltech.groupware.vctn.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 휴가 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record VctnFindQuery(
		/***
		 * 휴가 사용자 ID
		 */
		String vctnUserId,

		/***
		 * 휴가 구분 코드
		 */
		String vctnSeCd,

		/***
		 * 휴가 시작 일자
		 */
		String vctnBgngYmd) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(vctnUserId) || ObjectUtils.isEmpty(vctnSeCd) || ObjectUtils.isEmpty(vctnBgngYmd);
	}
}