package kr.co.soltech.groupware.atrz.opnn.presentation.dto;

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
 * 결재 의견 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AtrzOpnnResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	@JsonProperty("id")
	@JsonAlias("opnn_id")
	private String opnnId;

	/***
	 * 의견 상위 ID
	 */
	@JsonProperty("upper_id")
	@JsonAlias("opnn_up_id")
	private String opnnUpId;

	/***
	 * 문서 번호
	 */
	@JsonProperty("doc_no")
	@JsonAlias("doc_no")
	private String docNo;

	/***
	 * 의견 내용
	 */
	@JsonProperty("content")
	@JsonAlias("opnn_cn")
	private String opnnCn;

	/***
	 * 등록 일시
	 */
	@JsonProperty("date")
	@JsonAlias("reg_dt")
	private String regDt;

	/***
	 * 등록자 ID
	 */
	@JsonProperty("user_id")
	@JsonAlias("rgtr_id")
	private String rgtrId;

	/***
	 * 등록자 명
	 */
	@JsonProperty("user_name")
	@JsonAlias("rgtr_nm")
	private String rgtrNm;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.regDt = regDt == null ? "" : SoltechUtils.parseDateToString(regDt, "yyyy-MM-dd HH:mm:ss");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}