package kr.co.soltech.groupware.file.application.dto;

import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.file.presentation.dto.FileResponse;
import lombok.Builder;

/***
 * 파일 Download Query DTO 레코드
 */
@Builder(toBuilder = true)
public record FileDownloadQuery(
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
		String fileMimeType,

		/***
		 * 등록자 ID
		 */
		String rgtrId,

		/***
		 * 등록자 명
		 */
		String rgtrNm,

		/***
		 * 등록 일자
		 */
		String regDt) {

	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(fileId) || ObjectUtils.isEmpty(filePath);
	}

	/***
	 * FileResponse to FileDownloadQuery
	 * 
	 * @param dto : 파일 Download Query DTO 레코드
	 * @return 파일 엔티티 클래스
	 */
	public static FileDownloadQuery of(FileResponse dto) {
		return FileDownloadQuery.builder().fileId(dto.getFileId()).dmnClsfId(dto.getDmnClsfId()).fileNm(dto.getFileNm())
				.filePath(dto.getFilePath()).orgnflNm(dto.getOrgnflNm()).fileExtnNm(dto.getFileExtnNm())
				.fileSz(dto.getFileSz()).fileMimeType(dto.getFileMimeType()).rgtrId(dto.getRgtrId())
				.regDt(dto.getRegDt()).build();
	}
}