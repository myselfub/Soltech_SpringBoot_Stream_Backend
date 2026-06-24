package kr.co.soltech.groupware.menu.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 메뉴 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MenuResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메뉴 ID
	 */
	@JsonProperty("id")
	@JsonAlias("menu_id")
	private String menuId;

	/***
	 * 메뉴 명
	 */
	@JsonProperty("name")
	@JsonAlias("menu_nm")
	private String menuNm;

	/***
	 * 메뉴 설명
	 */
	@JsonProperty("explan")
	@JsonAlias("menu_expln")
	private String menuExpln;

	/***
	 * 메뉴 URL
	 */
	@JsonProperty("url")
	@JsonAlias("menu_url")
	private String menuUrl;

	/***
	 * 상위 메뉴 ID
	 */
	@JsonProperty("upper_id")
	@JsonAlias("up_menu_id")
	private String upMenuId;

	/***
	 * 메뉴 깊이
	 */
	@JsonProperty("depth")
	@JsonAlias("menu_dpth")
	private int menuDpth;

	/***
	 * 메뉴 API 여부
	 */
	@JsonProperty("api_yn")
	@JsonAlias("menu_api_yn")
	private YesNoTypeEnum menuApiYn;

	/***
	 * 메뉴 팝업 여부
	 */
	@JsonProperty("popup_yn")
	@JsonAlias("menu_popup_yn")
	private YesNoTypeEnum menuPopupYn;

	/***
	 * 메뉴 사용자정의 값
	 */
	@JsonProperty("user_def_value")
	@JsonAlias("menu_user_dfn_vl")
	private String menuUserDfnVl;

	/***
	 * 메뉴 시작 일자
	 */
	@JsonProperty("begin_ymd")
	@JsonAlias("menu_bgng_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String menuBgngYmd;

	/***
	 * 메뉴 종료 일자
	 */
	@JsonProperty("end_ymd")
	@JsonAlias("menu_end_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String menuEndYmd;

	/***
	 * 메뉴 순번
	 */
	@JsonProperty("sequnce")
	@JsonAlias("menu_sn")
	private String menuSn;

	/***
	 * 사용 여부
	 */
	@JsonProperty("use_yn")
	@JsonAlias("use_yn")
	private String useYn;

	/***
	 * 등록 일시
	 */
	@JsonProperty("regist_date")
	@JsonAlias("reg_dt")
	private String regDt;

	/***
	 * 등록자 ID
	 */
	@JsonProperty("regist_id")
	@JsonAlias("rgtr_id")
	private String rgtrId;

	/***
	 * 수정 일시
	 */
	@JsonProperty("modify_date")
	@JsonAlias("mdfcn_dt")
	private String mdfcnDt;

	/***
	 * 수정자 ID
	 */
	@JsonProperty("modify_id")
	@JsonAlias("mdfr_id")
	private String mdfrId;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.menuBgngYmd = menuBgngYmd == null ? "" : SoltechUtils.parseDateToString(menuBgngYmd, "yyyy-MM-dd");
		this.menuEndYmd = menuEndYmd == null ? "" : SoltechUtils.parseDateToString(menuEndYmd, "yyyy-MM-dd");
		this.regDt = regDt == null ? "" : SoltechUtils.parseDateToString(regDt, "yyyy-MM-dd HH:mm:ss");
		this.mdfcnDt = mdfcnDt == null ? "" : SoltechUtils.parseDateToString(mdfcnDt, "yyyy-MM-dd HH:mm:ss");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}