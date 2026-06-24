package kr.co.soltech.groupware.msg.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 메세지 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record MsgDelCommand(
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
		String msgCd) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(msgLang) || ObjectUtils.isEmpty(msgClsf) || ObjectUtils.isEmpty(msgCd);
	}
}