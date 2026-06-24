package kr.co.soltech.groupware.hldy.presentation.dto;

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
 * 휴일 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class HldyResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 일자
	 */
	@JsonProperty("ymd")
	@JsonAlias("hldy_ymd")
	private String hldyYmd;

	/***
	 * 휴일 일자 순번
	 */
	@JsonProperty("sequnce")
	@JsonAlias("hldy_ymd_sn")
	private int hldyYmdSn;

	/***
	 * 휴일 명
	 */
	@JsonProperty("name")
	@JsonAlias("hldy_nm")
	private String hldyNm;

	/***
	 * 휴일 비고
	 */
	@JsonProperty("remark")
	@JsonAlias("hldy_rmrk")
	private String hldyRmrk;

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
		this.hldyYmd = hldyYmd == null ? "" : SoltechUtils.parseDateToString(hldyYmd, "yyyy-MM-dd");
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