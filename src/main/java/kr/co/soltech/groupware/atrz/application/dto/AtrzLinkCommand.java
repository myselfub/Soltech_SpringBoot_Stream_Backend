package kr.co.soltech.groupware.atrz.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Builder;

/***
 * 결재 연계 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzLinkCommand(
		/***
		 * 문서 구분 코드
		 */
		String docSeCd,

		/***
		 * 기안자 ID
		 */
		String drftrId,

		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 결재 맵핑 정보
		 */
		Map<String, Object> atrzMapping,

		/***
		 * 문자열 기간 시작 일시
		 */
		String strPrdBgngYmd,

		/***
		 * 문자열 기간 종료 일시
		 */
		String strPrdEndYmd,

		/***
		 * 기간 시작 일시
		 */
		LocalDateTime prdBgngYmd,

		/***
		 * 기간 종료 일시
		 */
		LocalDateTime prdEndYmd,

		/***
		 * 휴일 포함 여부
		 */
		boolean containsHldy,

		/***
		 * 휴일 목록
		 */
		Set<LocalDate> holidaysSet,

		/***
		 * 기간 날짜 차이 리스트
		 */
		List<LocalDateTime> betweenLocalDateTimeList) {
	/***
	 * 기간 차이 조회
	 * 
	 * @return 기간 차이
	 */
	public double getPrdDay() {
		return (double) betweenLocalDateTimeList.size();
	}
}