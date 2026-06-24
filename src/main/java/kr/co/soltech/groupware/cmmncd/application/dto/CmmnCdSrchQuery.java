package kr.co.soltech.groupware.cmmncd.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 공통코드 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdSrchQuery(
		/***
		 * 공통코드 분류 ID
		 */
		String cmmnCdClsfId,

		/***
		 * 공통코드 ID
		 */
		String cmmnCdId,

		/***
		 * 공통코드 명
		 */
		String cmmnCdNm,

		/***
		 * 공통코드 상위 분류 ID
		 */
		String cmmnCdUpClsfId,

		/***
		 * 공통코드 상위 ID
		 */
		String cmmnCdUpId,

		/***
		 * 공통코드 사용자정의 값1
		 */
		String cmmnCdUserDfnVl1,

		/***
		 * 공통코드 사용자정의 값2
		 */
		String cmmnCdUserDfnVl2,

		/***
		 * 공통코드 사용자정의 값3
		 */
		String cmmnCdUserDfnVl3) {
	/***
	 * 공통코드 ID 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalidCmmnCdId() {
		return ObjectUtils.isEmpty(cmmnCdId);
	}
}