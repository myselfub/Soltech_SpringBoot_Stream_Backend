package kr.co.soltech.groupware.schdl.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 일정 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SchdlResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 일정 ID
	 */
	@JsonProperty("id")
	@JsonAlias("schdl_id")
	private String schdlId;

	/***
	 * 일정 사용자 ID
	 */
	@JsonProperty("user_id")
	@JsonAlias("schdl_user_id")
	private String schdlUserId;

	/***
	 * 일정 사용자 명
	 */
	@JsonProperty("user_name")
	@JsonAlias("schdl_user_nm")
	private String schdlUserNm;

	/***
	 * 일정 구분 코드
	 */
	@JsonProperty("se_cd")
	@JsonAlias("schdl_se_cd")
	private String schdlSeCd;

	/***
	 * 일정 구분 명
	 */
	@JsonProperty("se_name")
	@JsonAlias("schdl_se_nm")
	private String schdlSeNm;

	/***
	 * 일정 제목
	 */
	@JsonProperty("title")
	@JsonAlias("schdl_ttl")
	private String schdlTtl;

	/***
	 * 일정 내용
	 */
	@JsonProperty("content")
	@JsonAlias("schdl_cn")
	private String schdlCn;

	/***
	 * 일정 시작 일시
	 */
	@JsonProperty("begin_date")
	@JsonAlias("schdl_bgng_dt")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String schdlBgngDt;

	/***
	 * 일정 종료 일시
	 */
	@JsonProperty("end_date")
	@JsonAlias("schdl_end_dt")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String schdlEndDt;

	/***
	 * 일정 공개 여부
	 */
	@JsonProperty("release_yn")
	@JsonAlias("schdl_rls_yn")
	private YesNoTypeEnum schdlRlsYn;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.schdlBgngDt = schdlBgngDt == null ? ""
				: SoltechUtils.parseDateToString(schdlBgngDt, "yyyy-MM-dd HH:mm:ss");
		this.schdlEndDt = schdlEndDt == null ? "" : SoltechUtils.parseDateToString(schdlEndDt, "yyyy-MM-dd HH:mm:ss");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}