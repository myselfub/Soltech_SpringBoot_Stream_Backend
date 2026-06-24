package kr.co.soltech.groupware.atrz.frm.application.dto;

import java.util.Map;

import lombok.Builder;

/***
 * 결재 양식 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzFrmUpsertCommand(
		/***
		 * 문서 구분 코드
		 */
		String docSeCd,

		/***
		 * 결재 양식 데이터
		 */
		Map<String, Object> atrzFrmData) {
}