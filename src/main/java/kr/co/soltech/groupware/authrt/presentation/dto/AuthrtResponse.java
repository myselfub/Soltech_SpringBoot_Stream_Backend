package kr.co.soltech.groupware.authrt.presentation.dto;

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
 * 권한 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthrtResponse implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 구분 코드
	 */
	@JsonProperty("se_code")
	@JsonAlias("authrt_se_cd")
	private String authrtSeCd;

	/***
	 * 권한 구분 명
	 */
	@JsonProperty("se_name")
	@JsonAlias("authrt_se_nm")
	private String authrtSeNm;

	/***
	 * 메뉴 ID
	 */
	@JsonProperty("menu_id")
	@JsonAlias("menu_id")
	private String menuId;

	/***
	 * 권한 시작 일자
	 */
	@JsonProperty("begin_ymd")
	@JsonAlias("authrt_bgng_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String authrtBgngYmd;

	/***
	 * 권한 종료 일자
	 */
	@JsonProperty("end_ymd")
	@JsonAlias("authrt_end_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String authrtEndYmd;

	/***
	 * 메소드 리스트
	 */
	@JsonProperty("method_list")
	@JsonAlias("mthd_list")
	private String mthdList;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.authrtBgngYmd = authrtBgngYmd == null ? "" : SoltechUtils.parseDateToString(authrtBgngYmd, "yyyyMMdd");
		this.authrtEndYmd = authrtEndYmd == null ? "" : SoltechUtils.parseDateToString(authrtEndYmd, "yyyyMMdd");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}