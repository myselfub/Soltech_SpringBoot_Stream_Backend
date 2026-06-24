package kr.co.soltech.groupware.atrz.frm.presentation.dto;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 결재 양식 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AtrzFrmResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 구분 코드
	 */
	@JsonProperty("se_code")
	@JsonAlias("doc_se_cd")
	private String docSeCd;

	/***
	 * 문서 구분 명
	 */
	@JsonProperty("se_name")
	@JsonAlias("doc_se_nm")
	private String docSeNm;

	/***
	 * 결재 양식 데이터
	 */
	@JsonProperty("form_data")
	@JsonAlias("atrz_frm_data")
	private Map<String, Object> atrzFrmData;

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