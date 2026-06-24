package kr.co.soltech.groupware.atdc.application.dto;

import lombok.Builder;

/***
 * 근태 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtdcSrchQuery(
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
}