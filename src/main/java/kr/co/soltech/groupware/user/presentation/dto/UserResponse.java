package kr.co.soltech.groupware.user.presentation.dto;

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
 * 사용자 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResponse implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 ID
	 */
	@JsonProperty("id")
	@JsonAlias("user_id")
	private String userId;

	/***
	 * 사용자 비밀번호
	 */
	@JsonProperty("password")
	@JsonAlias("user_pw")
	private String userPw;

	/***
	 * 사용자 사원 번호
	 */
	@JsonProperty("emp_no")
	@JsonAlias("user_emp_no")
	private String userEmpNo;

	/***
	 * 사용자 명
	 */
	@JsonProperty("name")
	@JsonAlias("user_nm")
	private String userNm;

	/***
	 * 사용자 핸드폰 번호
	 */
	@JsonProperty("hp_no")
	@JsonAlias("user_hp_no")
	private String userHpNo;

	/***
	 * 사용자 이메일
	 */
	@JsonProperty("email")
	@JsonAlias("user_eml")
	private String userEml;

	/***
	 * 사용자 주소
	 */
	@JsonProperty("address")
	@JsonAlias("user_addr")
	private String userAddr;

	/***
	 * 사용자 출생 일자
	 */
	@JsonProperty("birthday")
	@JsonAlias("user_brth_ymd")
	private String userBrthYmd;

	/***
	 * 사용자 사진 파일 경로
	 */
	@JsonProperty("photo_file_path")
	@JsonAlias("user_photo_file_path")
	private String userPhotoFilePath;

	/***
	 * 사용자 입사 일자
	 */
	@JsonProperty("jncmp_ymd")
	@JsonAlias("user_jncmp_ymd")
	private String userJncmpYmd;

	/***
	 * 사용자 사무실 전화번호
	 */
	@JsonProperty("ofc_telno")
	@JsonAlias("user_ofc_telno")
	private String userOfcTelno;

	/***
	 * 사용자 근태 ID
	 */
	@JsonProperty("atdc_id")
	@JsonAlias("user_atdc_id")
	private int userAtdcId;

	/***
	 * 사용자 부서 구분 코드
	 */
	@JsonProperty("dept_se_cd")
	@JsonAlias("user_dept_se_cd")
	private String userDeptSeCd;

	/***
	 * 사용자 부서 구분 명
	 */
	@JsonProperty("dept_se_nm")
	@JsonAlias("user_dept_se_nm")
	private String userDeptSeNm;

	/***
	 * 사용자 전체 부서 명
	 */
	@JsonProperty("whol_dept_nm")
	@JsonAlias("user_whol_dept_nm")
	private String userWholDeptNm;

	/***
	 * 사용자 직급 구분 코드
	 */
	@JsonProperty("jbgd_se_cd")
	@JsonAlias("user_jbgd_se_cd")
	private String userJbgdSeCd;

	/***
	 * 사용자 직급 구분 명
	 */
	@JsonProperty("jbgd_se_nm")
	@JsonAlias("user_jbgd_se_nm")
	private String userJbgdSeNm;

	/***
	 * 사용자 권한 구분 코드
	 */
	@JsonProperty("auth_se_cd")
	@JsonAlias("user_authrt_se_cd")
	private String userAuthrtSeCd;

	/***
	 * 사용자 권한 구분 명
	 */
	@JsonProperty("auth_se_nm")
	@JsonAlias("user_authrt_se_nm")
	private String userAuthrtSeNm;

	/***
	 * IP 정보
	 */
	@JsonProperty("ip")
	@JsonAlias("user_ip")
	private String userIp;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
		this.userBrthYmd = userBrthYmd == null ? "" : SoltechUtils.parseDateToString(userBrthYmd, "yyyy-MM-dd");
		this.userJncmpYmd = userJncmpYmd == null ? "" : SoltechUtils.parseDateToString(userJncmpYmd, "yyyy-MM-dd");
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}