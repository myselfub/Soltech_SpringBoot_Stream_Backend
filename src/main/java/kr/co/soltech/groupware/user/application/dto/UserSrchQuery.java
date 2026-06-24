package kr.co.soltech.groupware.user.application.dto;

import lombok.Builder;

/***
 * 사용자 목록 조회 Query DTO 레코드
 */
@Builder(toBuilder = true)
public record UserSrchQuery(
		/***
		 * 사용자 ID
		 */
		String userId,

		/***
		 * 사용자 사원 번호
		 */
		String userEmpNo,

		/***
		 * 사용자 명
		 */
		String userNm,

		/***
		 * 사용자 출생 일자
		 */
		String userBrthYmd,

		/***
		 * 사용자 입사 일자
		 */
		String userJncmpYmd,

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