
package kr.co.soltech.groupware.atrz.frm.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 결재 양식 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzFrmFindQuery(
		/***
		 * 문서 구분 코드
		 */
		String docSeCd) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(docSeCd);
	}
}