package kr.co.soltech.groupware.cmmncdclsf.application.dto;

import lombok.Builder;

/***
 * 공통코드 분류 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdClsfUpsertCommand(
		/***
		 * 공통코드 분류 ID
		 */
		String cmmnCdClsfId,

		/***
		 * 공통코드 분류 명
		 */
		String cmmnCdClsfNm,

		/***
		 * 공통코드 분류 설명
		 */
		String cmmnCdClsfExpln,

		/***
		 * 공통코드 분류 사용자정의 값1
		 */
		String cmmnCdClsfUserDfnVl1) {
}