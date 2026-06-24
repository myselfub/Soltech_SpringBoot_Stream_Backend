package kr.co.soltech.groupware.atrz.frm.presentation.dto;

import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmUpsertCommand;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 양식 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzFrmUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 구분 코드
	 */
	@NotBlank
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String seCode;

	/***
	 * 결재 양식 데이터
	 */
	@NotBlank
	private Map<String, Object> formData;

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
	 * {@link AtrzFrmUpsertRequest} to {@link AtrzFrmUpsertCommand}
	 * 
	 * @return 결재 양식 등록/수정 Command DTO 레코드
	 */
	public AtrzFrmUpsertCommand toCommand() {
		return AtrzFrmUpsertCommand.builder().docSeCd(seCode).atrzFrmData(formData).build();
	}
}