package kr.co.soltech.groupware.hldy.application.dto;

import lombok.Builder;

/***
 * 휴일 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record HldySrchQuery(
		/***
		 * 휴일 일자
		 */
		String hldyYmd,

		/***
		 * 휴일 일자 순번
		 */
		int hldyYmdSn,

		/***
		 * 휴일 명
		 */
		String hldyNm) {
}