package kr.co.soltech.groupware.atrz.opnn.application.dto;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.Builder;

/***
 * 결재 의견 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record AtrzOpnnUpsertCommand(
		/***
		 * 의견 ID
		 */
		String opnnId,

		/***
		 * 의견 상위 ID
		 */
		String opnnUpId,

		/***
		 * 문서 번호
		 */
		String docNo,

		/***
		 * 의견 내용
		 */
		String opnnCn,

		/***
		 * 등록자 ID
		 */
		String rgtrId) {
	/***
	 * 등록자 ID 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalidRgtrId() {
		return ObjectUtils.isEmpty(rgtrId);
	}

	/***
	 * Create / Update 판별
	 * 
	 * @return Create 여부
	 */
	private boolean isCreate() {
		return ObjectUtils.isEmpty(opnnId) || "0".equals(opnnId);
	}

	/***
	 * ID 유효성 체크
	 * 
	 * @return 결재 의견 등록/수정 Command DTO 레코드
	 */
	private void idInvalidCheck(String id) throws Exception {
		try {
			SoltechUtils.base62Decode(opnnId);
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "opnnId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
	}

	/***
	 * ID 전처리
	 * 
	 * @return 결재 의견 등록/수정 Command DTO 레코드
	 */
	public AtrzOpnnUpsertCommand prepareId() throws Exception {
		if (isCreate()) {
			return this.toBuilder().opnnId(SoltechUtils.createEncodeId()).build();
		}
		idInvalidCheck(opnnId);

		return this;
	}
}