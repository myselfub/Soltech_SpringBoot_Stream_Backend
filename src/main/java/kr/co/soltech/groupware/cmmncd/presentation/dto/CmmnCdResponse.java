package kr.co.soltech.groupware.cmmncd.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 공통코드 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CmmnCdResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@JsonProperty("clsf_id")
	@JsonAlias("cmmn_cd_clsf_id")
	private String cmmnCdClsfId;

	/***
	 * 공통코드 분류 명
	 */
	@JsonProperty("clsf_name")
	@JsonAlias("cmmn_cd_clsf_nm")
	private String cmmnCdClsfNm;

	/***
	 * 공통코드 ID
	 */
	@JsonProperty("id")
	@JsonAlias("cmmn_cd_id")
	private String cmmnCdId;

	/***
	 * 공통코드 명
	 */
	@JsonProperty("name")
	@JsonAlias("cmmn_cd_nm")
	private String cmmnCdNm;

	/***
	 * 공통코드 설명
	 */
	@JsonProperty("explan")
	@JsonAlias("cmmn_cd_expln")
	private String cmmnCdExpln;

	/***
	 * 공통코드 상위 분류 ID
	 */
	@JsonProperty("upper_clsf_id")
	@JsonAlias("cmmn_cd_up_clsf_id")
	private String cmmnCdUpClsfId;

	/***
	 * 공통코드 상위 ID
	 */
	@JsonProperty("upper_id")
	@JsonAlias("cmmn_cd_up_id")
	private String cmmnCdUpId;

	/***
	 * 공통코드 사용자정의 값1
	 */
	@JsonProperty("user_def_value1")
	@JsonAlias("cmmn_cd_user_dfn_vl1")
	private String cmmnCdUserDfnVl1;

	/***
	 * 공통코드 사용자정의 값2
	 */
	@JsonProperty("user_def_value2")
	@JsonAlias("cmmn_cd_user_dfn_vl2")
	private String cmmnCdUserDfnVl2;

	/***
	 * 공통코드 사용자정의 값3
	 */
	@JsonProperty("user_def_value3")
	@JsonAlias("cmmn_cd_user_dfn_vl3")
	private String cmmnCdUserDfnVl3;

	/***
	 * 공통코드 정렬 번호
	 */
	@JsonProperty("sort_no")
	@JsonAlias("cmmn_cd_sort_no")
	private int cmmnCdSortNo;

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
}