package kr.co.soltech.groupware.hldy.application.dto;

import lombok.Builder;

/***
 * 휴일 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record HldyUpsertCommand(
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
		String hldyNm,

		/***
		 * 휴일 비고
		 */
		String hldyRmrk) {
}