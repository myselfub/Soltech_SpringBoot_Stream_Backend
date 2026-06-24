package kr.co.soltech.groupware.cmmncdclsf.application.dto;

import lombok.Builder;

/***
 * 공통코드 분류 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdClsfSrchQuery(
		/***
		 * 공통코드 분류 ID
		 */
		String cmmnCdClsfId,

		/***
		 * 공통코드 분류 명
		 */
		String cmmnCdClsfNm) {
}