package kr.co.soltech.groupware.file.application.dto;

import lombok.Builder;

/***
 * 파일 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record FileSrchQuery(
		/***
		 * 파일 ID
		 */
		String fileId,

		/***
		 * 도메인 분류 ID
		 */
		String dmnClsfId,

		/***
		 * 파일 명
		 */
		String fileNm,

		/***
		 * 파일 확장자 명
		 */
		String fileExtnNm,

		/***
		 * 파일 크기
		 */
		long fileSz,

		/***
		 * 등록자 ID
		 */
		String rgtrId,

		/***
		 * 등록 일자
		 */
		String regDt) {
}