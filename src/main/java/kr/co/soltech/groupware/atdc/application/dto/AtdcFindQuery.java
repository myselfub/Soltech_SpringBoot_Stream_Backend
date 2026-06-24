package kr.co.soltech.groupware.atdc.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 근태 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtdcFindQuery(
		/***
		 * 근태 사용자 ID
		 */
		String atdcUserId,

		/***
		 * 근태 일자
		 */
		String atdcYmd,

		/***
		 * 근태 시각
		 */
		String atdcTm,

		/***
		 * 근태 구분 코드
		 */
		String atdcSeCd) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return (ObjectUtils.isEmpty(atdcUserId))
				|| (ObjectUtils.isEmpty(atdcYmd) || (ObjectUtils.isEmpty(atdcTm)) || (ObjectUtils.isEmpty(atdcSeCd)));
	}
}