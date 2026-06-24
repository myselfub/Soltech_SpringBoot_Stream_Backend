package kr.co.soltech.groupware.schdl.application.dto;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.Builder;

/***
 * 일정 등록/수정 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record SchdlUpsertCommand(
		/***
		 * 일정 ID
		 */
		String schdlId,

		/***
		 * 일정 사용자 ID
		 */
		String schdlUserId,

		/***
		 * 일정 구분 코드
		 */
		String schdlSeCd,

		/***
		 * 일정 제목
		 */
		String schdlTtl,

		/***
		 * 일정 내용
		 */
		String schdlCn,

		/***
		 * 일정 시작 일시
		 */
		String schdlBgngDt,

		/***
		 * 일정 종료 일시
		 */
		String schdlEndDt,

		/***
		 * 일정 공개 여부
		 */
		YesNoTypeEnum schdlRlsYn) {
	/***
	 * Create / Update 판별
	 * 
	 * @return Create 여부
	 */
	private boolean isCreate() {
		return ObjectUtils.isEmpty(schdlId) || "0".equals(schdlId);
	}

	/***
	 * ID 유효성 체크
	 * 
	 * @return 일정 등록/수정 Command DTO 레코드
	 */
	private void idInvalidCheck(String id) throws Exception {
		try {
			SoltechUtils.base62Decode(id);
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "schdlId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
	}

	/***
	 * ID 전처리
	 * 
	 * @return 일정 등록/수정 Command DTO 레코드
	 */
	public SchdlUpsertCommand prepareId() throws Exception {
		if (isCreate()) {
			return this.toBuilder().schdlId(SoltechUtils.createEncodeId()).build();
		}
		idInvalidCheck(schdlId);

		return this;
	}
}