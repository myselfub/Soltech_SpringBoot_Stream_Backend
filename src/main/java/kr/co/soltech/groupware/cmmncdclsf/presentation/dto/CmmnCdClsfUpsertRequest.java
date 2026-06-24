package kr.co.soltech.groupware.cmmncdclsf.presentation.dto;

import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfUpsertCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 분류 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdClsfUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 공통코드 분류 명
	 */
	@Size(min = 1, max = 40, message = "VALID_0002")
	private String name;

	/***
	 * 공통코드 분류 설명
	 */
	@Size(max = 500, message = "VALID_0002")
	private String explanation;

	/***
	 * 공통코드 분류 사용자정의 값1
	 */
	@Size(max = 400, message = "VALID_0002")
	private String userDefValue1;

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
	 * {@link CmmnCdClsfUpsertRequest} to {@link CmmnCdClsfUpsertCommand}
	 * 
	 * @return 공통코드 등록/수정 Command DTO 레코드
	 */
	public CmmnCdClsfUpsertCommand toCommand() {
		return CmmnCdClsfUpsertCommand.builder().cmmnCdClsfId(id).cmmnCdClsfNm(name).cmmnCdClsfExpln(explanation)
				.cmmnCdClsfUserDfnVl1(userDefValue1).build();
	}
}