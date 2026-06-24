package kr.co.soltech.groupware.cmmncdclsf.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 공통코드 분류 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CmmnCdClsfResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@JsonProperty("id")
	@JsonAlias("cmmn_cd_clsf_id")
	private String cmmnCdClsfId;

	/***
	 * 공통코드 분류 명
	 */
	@JsonProperty("name")
	@JsonAlias("cmmn_cd_clsf_nm")
	private String cmmnCdClsfNm;

	/***
	 * 공통코드 분류 설명
	 */
	@JsonProperty("explanation")
	@JsonAlias("cmmn_cd_clsf_expln")
	private String cmmnCdClsfExpln;

	/***
	 * 공통코드 분류 사용자정의 값1
	 */
	@JsonProperty("user_def_value1")
	@JsonAlias("cmmn_cd_clsf_user_dfn_vl1")
	private String cmmnCdClsfUserDfnVl1;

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
}