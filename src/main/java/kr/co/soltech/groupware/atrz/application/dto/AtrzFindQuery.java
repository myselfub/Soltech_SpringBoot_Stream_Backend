package kr.co.soltech.groupware.atrz.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 결재 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzFindQuery(
		/***
		 * 결재자 ID
		 */
		String aprvrId,

		/***
		 * 문서 번호
		 */
		String docNo) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(docNo);
	}
}