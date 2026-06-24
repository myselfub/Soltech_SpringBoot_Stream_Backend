package kr.co.soltech.groupware.msg.application.dto;

import lombok.Builder;

/***
 * 메세지 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record MsgUpsertCommand(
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
		String msgNm,

		/***
		 * 메세지 내용
		 */
		String msgCn,

		/***
		 * 메세지 사용자정의 값1
		 */
		String msgUserDfnVl1,

		/***
		 * 메세지 사용자정의 값2
		 */
		String msgUserDfnVl2,

		/***
		 * 메세지 사용자정의 값3
		 */
		String msgUserDfnVl3,

		/***
		 * 메세지 사용자정의 값4
		 */
		String msgUserDfnVl4) {
}