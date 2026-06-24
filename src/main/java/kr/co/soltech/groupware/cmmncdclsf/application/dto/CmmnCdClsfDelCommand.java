package kr.co.soltech.groupware.cmmncdclsf.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 공통코드 분류 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record CmmnCdClsfDelCommand(
		/***
		 * 공통코드 분류 ID
		 */
		String cmmnCdClsfId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(cmmnCdClsfId);
	}
}