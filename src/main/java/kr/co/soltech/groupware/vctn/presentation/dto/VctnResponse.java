package kr.co.soltech.groupware.vctn.presentation.dto;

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
 * 휴가 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VctnResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴가 사용자 ID
	 */
	@JsonProperty("user_id")
	@JsonAlias("vctn_user_id")
	private String vctnUserId;

	/***
	 * 휴가 사용자 명
	 */
	@JsonProperty("user_name")
	@JsonAlias("vctn_user_nm")
	private String vctnUserNm;

	/***
	 * 사용자 부서 코드 명
	 */
	@JsonProperty("dept_se_name")
	@JsonAlias("user_dept_se_nm")
	private String userDeptSeNm;

	/***
	 * 사용자 전체 부서 명
	 */
	@JsonProperty("all_dept_name")
	@JsonAlias("user_whol_dept_nm")
	private String userWholDeptNm;

	/***
	 * 사용자 직급 코드 명
	 */
	@JsonProperty("jbgd_se_name")
	@JsonAlias("user_jbgd_se_nm")
	private String userJbgdSeNm;

	/***
	 * 휴가 구분 코드
	 */
	@JsonProperty("se_code")
	@JsonAlias("vctn_se_cd")
	private String vctnSeCd;

	/***
	 * 휴가 구분 명
	 */
	@JsonProperty("se_name")
	@JsonAlias("vctn_se_nm")
	private String vctnSeNm;

	/***
	 * 휴가 시작 일자
	 */
	@JsonProperty("begin_ymd")
	@JsonAlias("vctn_bgng_ymd")
	private String vctnBgngYmd;

	/***
	 * 휴가 종료 일자
	 */
	@JsonProperty("end_ymd")
	@JsonAlias("vctn_end_ymd")
	private String vctnEndYmd;

	/***
	 * 휴가 사용 수
	 */
	@JsonProperty("use_count")
	@JsonAlias("vctn_use_cnt")
	private String vctnUseCnt;

	/***
	 * 결재 문서 번호
	 */
	@JsonProperty("doc_no")
	@JsonAlias("atrz_doc_no")
	private String atrzDocNo;

	/***
	 * 기안 일자
	 */
	@JsonProperty("draft_ymd")
	@JsonAlias("drft_ymd")
	private String drftYmd;

	/***
	 * 결재 상태 구분 명
	 */
	@JsonProperty("stts_se_name")
	@JsonAlias("atrz_stts_se_nm")
	private String atrzSttsSeNm;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.vctnBgngYmd = vctnBgngYmd == null ? "" : SoltechUtils.parseDateToString(vctnBgngYmd, "yyyy-MM-dd");
		this.vctnEndYmd = vctnEndYmd == null ? "" : SoltechUtils.parseDateToString(vctnEndYmd, "yyyy-MM-dd");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}