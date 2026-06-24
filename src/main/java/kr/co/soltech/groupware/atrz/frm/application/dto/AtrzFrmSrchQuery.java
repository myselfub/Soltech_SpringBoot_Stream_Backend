
package kr.co.soltech.groupware.atrz.frm.application.dto;

import lombok.Builder;

/***
 * 결재 양식 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzFrmSrchQuery(
		/***
		 * 문서 구분 코드
		 */
		String docSeCd) {
}