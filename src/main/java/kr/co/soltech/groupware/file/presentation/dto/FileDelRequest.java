package kr.co.soltech.groupware.file.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.file.application.dto.FileDelCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 파일 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 파일 ID
	 */
	@NotBlank
	private String id;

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
	 * {@link FileDelRequest} to {@link FileDelCommand}
	 * 
	 * @return 파일 삭제 Command DTO 레코드
	 */
	public FileDelCommand toCommand() {
		return FileDelCommand.builder().fileId(id).build();
	}
}