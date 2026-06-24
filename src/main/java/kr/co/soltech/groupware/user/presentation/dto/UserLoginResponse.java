package kr.co.soltech.groupware.user.presentation.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/***
 * 사용자 로그인 응답 DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserLoginResponse implements BaseSerializer {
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
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}
}