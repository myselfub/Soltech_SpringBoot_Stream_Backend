package kr.co.soltech.groupware.file.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 파일 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 파일 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 도메인 분류 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String domainClsfId;

	/***
	 * 파일 명
	 */
	@Size(min = 1, max = 100, message = "VALID_0002")
	private String name;

	/***
	 * 파일 경로
	 */
	@Size(min = 1, max = 512, message = "VALID_0002")
	private String path;

	/***
	 * 원파일 명
	 */
	@Size(min = 1, max = 100, message = "VALID_0002")
	private String originalName;

	/***
	 * 파일 확장자 명
	 */
	@Size(max = 20, message = "VALID_0002")
	private String extensionName;

	/***
	 * 파일 크기
	 */
	@Digits(integer = 13, fraction = 0, message = "VALID_0002")
	private long size;

	/***
	 * 파일 MIME 유형
	 */
	@JsonProperty("mime_type")
	@Size(max = 100, message = "VALID_0002")
	private String mimeType;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}

	/***
	 * {@link FileUpsertRequest} to {@link FileUpsertCommand}
	 * 
	 * @return 파일 등록/수정 Command DTO 레코드
	 */
	public FileUpsertCommand toCommand() {
		return FileUpsertCommand.builder().fileId(id).dmnClsfId(domainClsfId).fileNm(name).filePath(path)
				.orgnflNm(originalName).fileExtnNm(extensionName).fileSz(size).fileMimeType(mimeType).build();
	}
}