package kr.co.soltech.groupware.atrz.opnn.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnDelCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 의견 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzOpnnDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	@NotBlank
	private String id;

	/***
	 * 등록자 ID
	 */
	private String userId;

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
	}

	/***
	 * {@link AtrzOpnnDelRequest} to {@link AtrzOpnnDelCommand}
	 * 
	 * @return 결재 의견 삭제 Command DTO 레코드
	 */
	public AtrzOpnnDelCommand toCommand() {
		return AtrzOpnnDelCommand.builder().opnnId(id).rgtrId(userId).build();
	}
}