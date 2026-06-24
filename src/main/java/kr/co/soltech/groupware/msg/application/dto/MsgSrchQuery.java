package kr.co.soltech.groupware.msg.application.dto;

import lombok.Builder;

/***
 * 메세지 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record MsgSrchQuery(
		/***
		 * 메세지 언어
		 */
		String msgLang,

		/***
		 * 메세지 분류
		 */
		String msgClsf,

		/***
		 * 메세지 코드
		 */
		String msgCd,

		/***
		 * 메세지 명
		 */
		String msgNm) {
}