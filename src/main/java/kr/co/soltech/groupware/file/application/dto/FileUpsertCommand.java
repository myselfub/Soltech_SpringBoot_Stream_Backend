package kr.co.soltech.groupware.file.application.dto;

import lombok.Builder;

/***
 * 파일 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record FileUpsertCommand(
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
		 * 파일 경로
		 */
		String filePath,

		/***
		 * 원파일 명
		 */
		String orgnflNm,

		/***
		 * 파일 확장자 명
		 */
		String fileExtnNm,

		/***
		 * 파일 크기
		 */
		long fileSz,

		/***
		 * 파일 MIME 유형
		 */
		String fileMimeType) {
}