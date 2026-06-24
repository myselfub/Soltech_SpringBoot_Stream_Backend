package kr.co.soltech.groupware.file.presentation.dto;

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
 * 파일 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 파일 ID
	 */
	@JsonProperty("id")
	@JsonAlias("file_id")
	private String fileId;

	/***
	 * 도메인 분류 ID
	 */
	@JsonProperty("domain_clsf_id")
	@JsonAlias("dmn_clsf_id")
	private String dmnClsfId;

	/***
	 * 파일 명
	 */
	@JsonProperty("name")
	@JsonAlias("file_nm")
	private String fileNm;

	/***
	 * 파일 경로
	 */
	@JsonProperty("path")
	@JsonAlias("file_path")
	private String filePath;

	/***
	 * 원파일 명
	 */
	@JsonProperty("original_name")
	@JsonAlias("orgnfl_nm")
	private String orgnflNm;

	/***
	 * 파일 확장자 명
	 */
	@JsonProperty("extension_name")
	@JsonAlias("file_extn_nm")
	private String fileExtnNm;

	/***
	 * 파일 크기
	 */
	@JsonProperty("size")
	@JsonAlias("file_sz")
	private Long fileSz;

	/***
	 * 파일 MIME 유형
	 */
	@JsonProperty("mime_type")
	@JsonAlias("file_mime_type")
	private String fileMimeType;

	/***
	 * 등록자 ID
	 */
	@JsonProperty("regist_id")
	@JsonAlias("rgtr_id")
	private String rgtrId;

	/***
	 * 등록자 명
	 */
	@JsonProperty("regist_name")
	@JsonAlias("rgtr_nm")
	private String rgtrNm;

	/***
	 * 등록 일자
	 */
	@JsonProperty("regist_date")
	@JsonAlias("reg_dt")
	private String regDt;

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