package kr.co.soltech.groupware.schdl.application.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.Builder;

/***
 * 일정 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record SchdlSrchQuery(
		/***
		 * 일정 ID
		 */
		String schdlId,

		/***
		 * 일정 사용자 ID
		 */
		String schdlUserId,

		/***
		 * 일정 구분 코드
		 */
		String schdlSeCd,

		/***
		 * 일정 제목
		 */
		String schdlTtl,

		/***
		 * 일정 내용
		 */
		String schdlCn,

		/***
		 * 일정 시작 일시
		 */
		String schdlBgngDt,

		/***
		 * 일정 공개 여부
		 */
		@Enumerated(EnumType.STRING)
		YesNoTypeEnum schdlRlsYn) {
}