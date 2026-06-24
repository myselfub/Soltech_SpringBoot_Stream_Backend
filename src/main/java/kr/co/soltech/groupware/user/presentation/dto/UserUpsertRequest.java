package kr.co.soltech.groupware.user.presentation.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.user.application.dto.UserUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 사용자 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 사용자 비밀번호
	 */
	@Size(min = 1, max = 100, message = "VALID_0002")
	private String password;

	/***
	 * 사용자 사원 번호
	 */
	@Size(min = 1, max = 10, message = "VALID_0002")
	@Digits(integer = 10, fraction = 0, message = "VALID_0002")
	private String empNo;

	/***
	 * 사용자 명
	 */
	@Size(min = 1, max = 40, message = "VALID_0002")
	private String name;

	/***
	 * 사용자 핸드폰 번호
	 */
	@Size(max = 20, message = "VALID_0002")
	private String hpNo;

	/***
	 * 사용자 이메일
	 */
	@Email
	@Size(max = 50, message = "VALID_0004")
	private String email;

	/***
	 * 사용자 주소
	 */
	@Size(max = 200, message = "VALID_0002")
	private String address;

	/***
	 * 사용자 출생 일자
	 */
	@Size(max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String birthday;

	/***
	 * 사용자 사진 파일 경로
	 */
	@Size(max = 255, message = "VALID_0002")
	private String photoFilePath;

	/***
	 * 사용자 입사 일자
	 */
	@Size(max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String jncmpYmd;

	/***
	 * 사용자 사무실 전화번호
	 */
	@Size(max = 13, message = "VALID_0002")
	@Digits(integer = 13, fraction = 0, message = "VALID_0002")
	private String ofcTelno;

	/***
	 * 사용자 근태 ID
	 */
	@Size(max = 4, message = "VALID_0002")
	@Digits(integer = 4, fraction = 0, message = "VALID_0002")
	private int atdcId;

	/***
	 * 사용자 부서 구분 코드
	 */
	@Size(max = 20, message = "VALID_0002")
	private String deptSeCode;

	/***
	 * 사용자 직급 구분 코드
	 */
	@Size(max = 20, message = "VALID_0002")
	private String jbgdSeCode;

	/***
	 * 사용자 권한 구분 코드
	 */
	@Size(max = 20, message = "VALID_0002")
	private String authSeCode;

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
	 * {@link UserUpsertRequest} to {@link UserUpsertCommand}
	 * 
	 * @return 사용자 등록/수정 Command DTO 레코드
	 */
	public UserUpsertCommand toCommand() {
		return UserUpsertCommand.builder().userId(id).userPw(password).userEmpNo(empNo).userNm(name).userHpNo(hpNo)
				.userEml(email).userAddr(address).userBrthYmd(birthday).userPhotoFilePath(photoFilePath)
				.userJncmpYmd(jncmpYmd).userOfcTelno(ofcTelno).userAtdcId(atdcId).userDeptSeCd(deptSeCode)
				.userJbgdSeCd(jbgdSeCode).userAuthrtSeCd(authSeCode).build();
	}
}