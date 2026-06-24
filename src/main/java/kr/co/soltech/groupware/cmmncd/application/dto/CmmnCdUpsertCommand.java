package kr.co.soltech.groupware.cmmncd.application.dto;

import lombok.Builder;

/***
 * 공통코드 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdUpsertCommand(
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
		 * 공통코드 설명
		 */
		String cmmnCdExpln,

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
		String cmmnCdUserDfnVl3,

		/***
		 * 공통코드 정렬 번호
		 */
		int cmmnCdSortNo) {
}