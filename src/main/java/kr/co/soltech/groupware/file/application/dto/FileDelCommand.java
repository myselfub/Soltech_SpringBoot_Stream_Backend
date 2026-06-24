package kr.co.soltech.groupware.file.application.dto;

import org.springframework.util.ObjectUtils;

import lombok.Builder;

/***
 * 파일 삭제 Command DTO 레코드
 */
@Builder(toBuilder = true)
public record FileDelCommand(
		/***
		 * 파일 ID
		 */
		String fileId) {
	/***
	 * 유효성 체크
	 * 
	 * @return 유효성 여부
	 */
	public boolean isInvalid() {
		return ObjectUtils.isEmpty(fileId);
	}
}