package kr.co.soltech.groupware.user.presentation.dto;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 사용자 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 ID
	 */
	private String id;

	/***
	 * 사용자 사원 번호
	 */
	private String empNo;

	/***
	 * 사용자 명
	 */
	private String name;

	/***
	 * 사용자 출생 일자
	 */
	private String birthday;

	/***
	 * 사용자 입사 일자
	 */
	private String jncmpYmd;

	/***
	 * 사용자 부서 구분 코드
	 */
	private String deptSeCd;

	/***
	 * 사용자 직급 구분 코드
	 */
	private String jbgdSeCd;

	/***
	 * 사용자 권한 구분 코드
	 */
	private String authSeCd;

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
		this.birthday = birthday == null ? "" : SoltechUtils.parseDateToString(birthday, "yyyyMMdd");
		this.jncmpYmd = jncmpYmd == null ? "" : SoltechUtils.parseDateToString(jncmpYmd, "yyyyMMdd");
	}

	/***
	 * {@link UserSrchRequest} to {@link UserSrchQuery}
	 * 
	 * @return 사용자 목록 조회 Query DTO 레코드
	 */
	public UserSrchQuery toQuery() {
		return UserSrchQuery.builder().userId(id).userEmpNo(empNo).userNm(name).userBrthYmd(birthday)
				.userJncmpYmd(jncmpYmd).userDeptSeCd(deptSeCd).userJbgdSeCd(jbgdSeCd).userAuthrtSeCd(authSeCd).build();
	}
}