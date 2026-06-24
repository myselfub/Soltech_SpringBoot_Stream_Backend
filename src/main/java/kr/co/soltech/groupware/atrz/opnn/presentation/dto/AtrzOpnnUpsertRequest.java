package kr.co.soltech.groupware.atrz.opnn.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnUpsertCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 의견 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzOpnnUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	@NotBlank
	@Size(max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 의견 상위 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String upperId;

	/***
	 * 문서 번호
	 */
	@Size(max = 10, message = "VALID_0002")
	private String docNo;

	/***
	 * 의견 내용
	 */
	@Size(max = 400, message = "VALID_0002")
	private String content;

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
	 * {@link AtrzOpnnUpsertRequest} to {@link AtrzOpnnUpsertCommand}
	 * 
	 * @return 결재 의견 등록/수정 Command DTO 레코드
	 */
	public AtrzOpnnUpsertCommand toCommand() {
		return AtrzOpnnUpsertCommand.builder().opnnId(id).opnnUpId(upperId).docNo(docNo).opnnCn(content).rgtrId(userId)
				.build();
	}
}