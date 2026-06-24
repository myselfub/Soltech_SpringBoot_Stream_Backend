package kr.co.soltech.groupware.vctn.application.dto;

import lombok.Builder;

/***
 * 휴가 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record VctnSrchQuery(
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
}