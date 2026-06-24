package kr.co.soltech.groupware.cmmncd.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 공통코드 상세 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdFindQuery(
		/***
		 * 공통코드 분류 ID
		 */
		String cmmnCdClsfId,

		/***
		 * 공통코드 ID
		 */
		String cmmnCdId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(cmmnCdClsfId) || ObjectUtils.isEmpty(cmmnCdId);
	}

	/***
	 * 공통코드 ID 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalidCmmnCdId() {
		return ObjectUtils.isEmpty(cmmnCdId);
	}
}