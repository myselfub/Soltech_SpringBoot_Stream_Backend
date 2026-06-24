package kr.co.soltech.groupware.atrz.presentation.dto;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 결재 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AtrzResponse implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	@JsonProperty("doc_no")
	@JsonAlias("doc_no")
	private String docNo;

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
	 * 기안 일자
	 */
	@JsonProperty("drft_ymd")
	@JsonAlias("drft_ymd")
	@JsonSerialize(using = CustomDateSerializer.class)
	private String drftYmd;

	/***
	 * 기안자 ID
	 */
	@JsonProperty("drftr_id")
	@JsonAlias("drftr_id")
	private String drftrId;

	/***
	 * 기안자 명
	 */
	@JsonProperty("drftr_name")
	@JsonAlias("drftr_nm")
	private String drftrNm;

	/***
	 * 기안자 전체 부서 명
	 */
	@JsonProperty("drftr_whol_dept_name")
	@JsonAlias("drftr_whol_dept_nm")
	private String drftrWholDeptNm;

	/***
	 * 기안자 직급 구분 명
	 */
	@JsonProperty("drftr_jbgd_se_name")
	@JsonAlias("drftr_jbgd_se_nm")
	private String drftrJbgdSeNm;

	/***
	 * 문서 제목
	 */
	@JsonProperty("title")
	@JsonAlias("doc_ttl")
	private String docTtl;

	/***
	 * 결재 데이터
	 * 
	 * { atrz_user1(결재자1): { date: "", emp_no: empNo }, atrz_user2(결재자2): { date:
	 * "", emp_no: empNo }, ... rfrnc_user1(참조자1): { date: "", emp_no: empNo }, ...
	 * cprt_user1(협조자1): { date: "", emp_no: empNo }, ... content1(내용): content }
	 */
	@JsonProperty("atrz_data")
	@JsonAlias("atrz_data")
	private Map<String, Object> atrzData;

	/***
	 * 결재 상태 구분 코드
	 */
	@JsonProperty("stts_se_code")
	@JsonAlias("atrz_stts_se_cd")
	private String atrzSttsSeCd;

	/***
	 * 결재 상태 구분 명
	 */
	@JsonProperty("stts_se_name")
	@JsonAlias("atrz_stts_se_nm")
	private String atrzSttsSeNm;

	/***
	 * 결재자 ID
	 */
	@JsonProperty("aprvr_id")
	@JsonAlias("aprvr_id")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String aprvrId;

	/***
	 * 결재자 명
	 */
	@JsonProperty("aprvr_name")
	@JsonAlias("aprvr_nm")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String aprvrNm;

	/***
	 * 결재 일시
	 */
	@JsonProperty("atrz_date")
	@JsonAlias("atrz_dt")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String atrzDt;

	/***
	 * 결재 데이터 KEY
	 */
	@JsonProperty("data_key")
	@JsonAlias("atrz_data_key")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String atrzDataKey;

	/***
	 * 결재 의견 수
	 */
	@JsonProperty("opnn_cnt")
	@JsonAlias("atrz_opnn_cnt")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String atrzOpnnCnt;

	/***
	 * 결재 의견 수
	 */
	@JsonProperty("opnn_list")
	@JsonAlias("atrz_opnn_list")
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private List<AtrzOpnnResponse> atrzOpnnList;

	/***
	 * 기안자 전체 부서 명
	 */
	@JsonProperty("file_yn")
	@JsonAlias("file_yn")
	private String fileYn;

	/***
	 * 결재 첨부파일 목록
	 */
	@JsonIgnore
	private List<MultipartFile> multipartFileList;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.drftYmd = drftYmd == null ? "" : SoltechUtils.parseDateToString(drftYmd, "yyyy-MM-dd");
		this.atrzDt = atrzDt == null ? "" : SoltechUtils.parseDateToString(atrzDt, "yyyy-MM-dd HH:mm:ss");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}