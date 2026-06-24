package kr.co.soltech.groupware.atrz.opnn.application.dto;

import lombok.Builder;

/***
 * 결재 의견 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzOpnnSrchQuery(
		/***
		 * 의견 ID
		 */
		String opnnId,

		/***
		 * 의견 상위 ID
		 */
		String opnnUpId,

		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 의견 내용
		 */
		String opnnCn,

		/***
		 * 등록 일시
		 */
		String regDt,

		/***
		 * 등록자 ID
		 */
		String rgtrId) {
}