package kr.co.soltech.groupware.atrz.application.dto;

import lombok.Builder;

/***
 * 결재 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzSrchQuery(
		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 문서 구분 코드
		 */
		String docSeCd,

		/***
		 * 기안 시작 일자
		 */
		String drftBgngYmd,

		/***
		 * 기안 종료 일자
		 */
		String drftEndYmd,

		/***
		 * 기안자 ID
		 */
		String drftrId,

		/***
		 * 문서 제목
		 */
		String docTtl,

		/***
		 * 결재 상태 구분 코드
		 */
		String atrzSttsSeCd,

		/***
		 * 결재자 ID
		 */
		String aprvrId) {
}