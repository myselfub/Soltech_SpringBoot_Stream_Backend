package kr.co.soltech.groupware.msg.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.msg.application.dto.MsgDelCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메세지 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MsgDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 언어
	 */
	@NotBlank
	private String lang;

	/***
	 * 메세지 분류
	 */
	@NotBlank
	private String clsf;

	/***
	 * 메세지 코드
	 */
	@NotBlank
	private String code;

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
	 * {@link MsgDelRequest} to {@link MsgDelCommand}
	 * 
	 * @return 메세지 삭제 Command DTO 레코드
	 */
	public MsgDelCommand toCommand() {
		return MsgDelCommand.builder().msgLang(lang).msgClsf(clsf).msgCd(code).build();
	}
}