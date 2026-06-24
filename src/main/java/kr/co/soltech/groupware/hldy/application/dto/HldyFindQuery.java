package kr.co.soltech.groupware.hldy.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 휴일 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record HldyFindQuery(
		/***
		 * 휴일 일자
		 */
		String hldyYmd,

		/***
		 * 휴일 일자 순번
		 */
		int hldyYmdSn) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(hldyYmd) || ObjectUtils.isEmpty(hldyYmdSn);
	}
}