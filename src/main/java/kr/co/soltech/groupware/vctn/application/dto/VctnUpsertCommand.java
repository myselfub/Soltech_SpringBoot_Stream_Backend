package kr.co.soltech.groupware.vctn.application.dto;

import java.math.BigDecimal;

import lombok.Builder;

/***
 * 휴가 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record VctnUpsertCommand(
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
		String vctnBgngYmd,

		/***
		 * 휴가 종료 일자
		 */
		String vctnEndYmd,

		/***
		 * 휴가 사용 수
		 */
		BigDecimal vctnUseCnt,

		/***
		 * 결재 문서 번호
		 */
		String atrzDocNo) {
}