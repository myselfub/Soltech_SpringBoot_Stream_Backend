package kr.co.soltech.groupware.msg.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 메세지 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MsgResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 언어
	 */
	@JsonProperty("lang")
	@JsonAlias("msg_lang")
	private String msgLang;

	/***
	 * 메세지 분류
	 */
	@JsonProperty("clsf")
	@JsonAlias("msg_clsf")
	private String msgClsf;

	/***
	 * 메세지 코드
	 */
	@JsonProperty("code")
	@JsonAlias("msg_cd")
	private String msgCd;

	/***
	 * 메세지 명
	 */
	@JsonProperty("name")
	@JsonAlias("msg_nm")
	private String msgNm;

	/***
	 * 메세지 내용
	 */
	@JsonProperty("content")
	@JsonAlias("msg_cn")
	private String msgCn;

	/***
	 * 메세지 사용자정의 값1
	 */
	@JsonProperty("user_def_value1")
	@JsonAlias("msg_user_dfn_vl1")
	private String msgUserDfnVl1;

	/***
	 * 메세지 사용자정의 값2
	 */
	@JsonProperty("user_def_value2")
	@JsonAlias("msg_user_dfn_vl2")
	private String msgUserDfnVl2;

	/***
	 * 메세지 사용자정의 값3
	 */
	@JsonProperty("user_def_value3")
	@JsonAlias("msg_user_dfn_vl3")
	private String msgUserDfnVl3;

	/***
	 * 메세지 사용자정의 값4
	 */
	@JsonProperty("user_def_value4")
	@JsonAlias("msg_user_dfn_vl4")
	private String msgUserDfnVl4;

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