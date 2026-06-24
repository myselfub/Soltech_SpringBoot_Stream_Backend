package kr.co.soltech.groupware.cmmncd.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdDelCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@NotBlank
	private String clsfId;

	/***
	 * 공통코드 ID
	 */
	@NotBlank
	private String id;

	/***
	 * 직렬화(데이터를 클라이언트로 보내기 전 포맷 변경)
	 */
	@Override
	public void serialize() {
	}

	/***
	 * 역직렬화(데이터를 클라이언트에서 가져오고 포맷 변경)
	 */
	@Override
	public void deserialize() {
	}

	/***
	 * {@link CmmnCdDelRequest} to {@link CmmnCdDelCommand}
	 * 
	 * @return 공통코드 삭제 Command DTO 레코드
	 */
	public CmmnCdDelCommand toCommand() {
		return CmmnCdDelCommand.builder().cmmnCdClsfId(clsfId).cmmnCdId(id).build();
	}
}