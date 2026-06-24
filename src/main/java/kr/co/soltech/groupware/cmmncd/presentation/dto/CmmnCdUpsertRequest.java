package kr.co.soltech.groupware.cmmncd.presentation.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdUpsertCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String clsfId;

	/***
	 * 공통코드 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 공통코드 명
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String name;

	/***
	 * 공통코드 설명
	 */
	@Size(max = 200, message = "VALID_0002")
	private String explan;

	/***
	 * 공통코드 상위 분류 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String upperClsfId;

	/***
	 * 공통코드 상위 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String upperId;

	/***
	 * 공통코드 사용자정의 값1
	 */
	@Size(max = 400, message = "VALID_0002")
	private String userDefValue1;

	/***
	 * 공통코드 사용자정의 값2
	 */
	@Size(max = 400, message = "VALID_0002")
	private String userDefValue2;

	/***
	 * 공통코드 사용자정의 값3
	 */
	@Size(max = 400, message = "VALID_0002")
	private String userDefValue3;

	/***
	 * 공통코드 정렬 번호
	 */
	@Size(min = 1, max = 4, message = "VALID_0002")
	@Digits(integer = 4, fraction = 0, message = "VALID_0002")
	private int sortNo;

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
	 * {@link CmmnCdUpsertRequest} to {@link CmmnCdUpsertCommand}
	 * 
	 * @return 공통코드 등록/수정 Command DTO 레코드
	 */
	public CmmnCdUpsertCommand toCommand() {
		return CmmnCdUpsertCommand.builder().cmmnCdClsfId(clsfId).cmmnCdId(id).cmmnCdNm(name).cmmnCdExpln(explan)
				.cmmnCdUpClsfId(upperClsfId).cmmnCdUpId(upperId).cmmnCdUserDfnVl1(userDefValue1)
				.cmmnCdUserDfnVl2(userDefValue2).cmmnCdUserDfnVl3(userDefValue3).build();
	}
}