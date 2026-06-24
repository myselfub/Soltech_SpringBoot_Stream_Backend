package kr.co.soltech.groupware.cmmncdclsf.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfDelCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 분류 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdClsfDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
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
	 * {@link CmmnCdClsfDelRequest} to CmmnCdClsfDeleteCommand
	 * 
	 * @return 공통코드 분류 삭제 Command DTO 레코드
	 */
	public CmmnCdClsfDelCommand toCommand() {
		return CmmnCdClsfDelCommand.builder().cmmnCdClsfId(id).build();
	}
}