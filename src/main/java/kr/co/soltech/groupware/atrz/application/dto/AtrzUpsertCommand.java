package kr.co.soltech.groupware.atrz.application.dto;

import java.util.List;
import java.util.Map;

import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import lombok.Builder;

/***
 * 결재 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzUpsertCommand(
		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 문서 구분 코드
		 */
		String docSeCd,

		/***
		 * 기안 일자
		 */
		String drftYmd,

		/***
		 * 기안자 ID
		 */
		String drftrId,

		/***
		 * 문서 제목
		 */
		String docTtl,

		/***
		 * 결재 데이터
		 */
		Map<String, Object> atrzData,

		/***
		 * 결재 상태 구분 코드
		 */
		String atrzSttsSeCd,

		/***
		 * 결재 첨부파일 목록
		 */
		List<MultipartFile> multipartFileList) {
	/***
	 * Create / Update 판별
	 * 
	 * @return Create 여부
	 */
	public boolean isCreate() {
		return ObjectUtils.isEmpty(docNo) || "0".equals(docNo) || !docNo.matches("^\\d{4}-\\d{4}$");
	}
}