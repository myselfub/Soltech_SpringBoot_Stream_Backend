package kr.co.soltech.groupware.user.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 사용자 엔티티 클래스
 */
@Comment("사용자 테이블")
@Entity(name = "USER_TABLE")
@Table(name = "user_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class UserEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 ID
	 */
	@Id
	@Column(length = 20, nullable = false)
	@Comment("사용자 ID")
	private String userId;

	/***
	 * 사용자 비밀번호
	 */
	@Column(length = 100, nullable = false)
	@Comment("사용자 비밀번호")
	private String userPw;

	/***
	 * 사용자 사원 번호
	 */
	@Column(length = 10, nullable = false)
	@Comment("사용자 사원 번호")
	private String userEmpNo;

	/***
	 * 사용자 명
	 */
	@Column(length = 40, nullable = false)
	@Comment("사용자 명")
	private String userNm;

	/***
	 * 사용자 핸드폰 번호
	 */
	@Column(length = 20)
	@Comment("사용자 핸드폰 번호")
	private String userHpNo;

	/***
	 * 사용자 이메일
	 */
	@Column(length = 50)
	@Comment("사용자 이메일")
	private String userEml;

	/***
	 * 사용자 주소
	 */
	@Column(length = 200)
	@Comment("사용자 주소")
	private String userAddr;

	/***
	 * 사용자 출생 일자
	 */
	@Column(length = 8)
	@Comment("사용자 출생 일자")
	private String userBrthYmd;

	/***
	 * 사용자 사진 파일 경로
	 */
	@Column(length = 255)
	@Comment("사용자 사진 파일 경로")
	private String userPhotoFilePath;

	/***
	 * 사용자 입사 일자
	 */
	@Column(length = 8)
	@Comment("사용자 입사 일자")
	private String userJncmpYmd;

	/***
	 * 사용자 사무실 전화번호
	 */
	@Column(length = 13)
	@Comment("사용자 사무실 전화번호")
	private String userOfcTelno;

	/***
	 * 사용자 근태 ID
	 */
	@Column(length = 4)
	@Comment("사용자 근태 ID(CAPS ID)")
	private int userAtdcId;

	/***
	 * 사용자 부서 구분 코드
	 */
	@Builder.Default
	@Column(length = 20)
	@Comment("사용자 부서 구분 코드")
	private String userDeptSeCd = "000000"; // 솔텍시스템

	/***
	 * 사용자 직급 구분 코드
	 */
	@Column(length = 20)
	@Comment("사용자 직급 구분 코드")
	private String userJbgdSeCd;

	/***
	 * 사용자 권한 구분 코드
	 */
	@Builder.Default
	@Column(length = 20)
	@Comment("사용자 권한 구분 코드")
	private String userAuthrtSeCd = "00030"; // 사용자

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.userBrthYmd = userBrthYmd == null ? "" : SoltechUtils.parseDateToString(userBrthYmd, "yyyyMMdd");
		this.userJncmpYmd = userJncmpYmd == null ? "" : SoltechUtils.parseDateToString(userJncmpYmd, "yyyyMMdd");
	}
}