package kr.co.soltech.groupware.user.application.dto;

import lombok.Builder;

/***
 * 사용자 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record UserUpsertCommand(
		/***
		 * 사용자 ID
		 */
		String userId,

		/***
		 * 사용자 비밀번호
		 */
		String userPw,

		/***
		 * 사용자 사원 번호
		 */
		String userEmpNo,

		/***
		 * 사용자 명
		 */
		String userNm,

		/***
		 * 사용자 핸드폰 번호
		 */
		String userHpNo,

		/***
		 * 사용자 이메일
		 */
		String userEml,

		/***
		 * 사용자 주소
		 */
		String userAddr,

		/***
		 * 사용자 출생 일자
		 */
		String userBrthYmd,

		/***
		 * 사용자 사진 파일 경로
		 */
		String userPhotoFilePath,

		/***
		 * 사용자 입사 일자
		 */
		String userJncmpYmd,

		/***
		 * 사용자 사무실 전화번호
		 */
		String userOfcTelno,

		/***
		 * 사용자 근태 ID
		 */
		int userAtdcId,

		/***
		 * 사용자 부서 구분 코드
		 */
		String userDeptSeCd,

		/***
		 * 사용자 직급 구분 코드
		 */
		String userJbgdSeCd,

		/***
		 * 사용자 권한 구분 코드
		 */
		String userAuthrtSeCd) {
}