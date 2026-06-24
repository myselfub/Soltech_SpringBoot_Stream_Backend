package kr.co.soltech.groupware.cmmncd.presentation.dto;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	private String clsfId;

	/***
	 * 공통코드 ID
	 */
	private String id;

	/***
	 * 공통코드 명
	 */
	private String name;

	/***
	 * 공통코드 상위 분류 ID
	 */
	private String upperClsfId;

	/***
	 * 공통코드 상위 ID
	 */
	private String upperId;

	/***
	 * 공통코드 사용자정의 값1
	 */
	private String userDefValue1;

	/***
	 * 공통코드 사용자정의 값2
	 */
	private String userDefValue2;

	/***
	 * 공통코드 사용자정의 값3
	 */
	private String userDefValue3;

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
	 * {@link CmmnCdSrchRequest} to {@link CmmnCdSrchQuery}
	 * 
	 * @return 공통코드 목록 조회 Query DTO 레코드
	 */
	public CmmnCdSrchQuery toQuery() {
		return CmmnCdSrchQuery.builder().cmmnCdClsfId(clsfId).cmmnCdId(id).cmmnCdNm(name).cmmnCdUpClsfId(upperClsfId)
				.cmmnCdUpId(upperId).cmmnCdUserDfnVl1(userDefValue1).cmmnCdUserDfnVl2(userDefValue2)
				.cmmnCdUserDfnVl3(userDefValue3).build();
	}
}