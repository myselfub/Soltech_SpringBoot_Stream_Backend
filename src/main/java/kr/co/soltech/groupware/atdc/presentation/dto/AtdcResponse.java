package kr.co.soltech.groupware.atdc.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 근태 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AtdcResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 근태 사용자 ID
	 */
	@JsonProperty("user_id")
	@JsonAlias("atdc_user_id")
	private String atdcUserId;

	/***
	 * 근태 사용자 명
	 */
	@JsonProperty("user_name")
	@JsonAlias("atdc_user_nm")
	private String atdcUserNm;

	/***
	 * 근태 일자
	 */
	@JsonProperty("ymd")
	@JsonAlias("atdc_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String atdcYmd;

	/***
	 * 근태 시각
	 */
	@JsonProperty("time")
	@JsonAlias("atdc_tm")
	private String atdcTm;

	/***
	 * 근태 구분 코드
	 */
	@JsonProperty("se_code")
	@JsonAlias("atdc_se_cd")
	private String atdcSeCd;

	/***
	 * 근태 명
	 */
	@JsonProperty("se_name")
	@JsonAlias("atdc_se_nm")
	private String atdcSeNm;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.atdcYmd = atdcYmd == null ? "" : SoltechUtils.parseDateToString(atdcYmd, "yyyy-MM-dd");
		this.atdcTm = atdcTm == null ? "" : SoltechUtils.parseDateToString(atdcTm, "HH:mm:ss");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}