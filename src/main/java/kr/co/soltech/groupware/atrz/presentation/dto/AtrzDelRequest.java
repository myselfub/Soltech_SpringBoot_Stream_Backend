package kr.co.soltech.groupware.atrz.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atrz.application.dto.AtrzDelCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	@NotBlank
	private String docNo;

	/***
	 * 기안자 ID
	 */
	private String drftrId;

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
	 * {@link AtrzDelRequest} to {@link AtrzDelCommand}
	 * 
	 * @return 결재 삭제 Command DTO 레코드
	 */
	public AtrzDelCommand toCommand() {
		return AtrzDelCommand.builder().docNo(docNo).drftrId(drftrId).build();
	}
}