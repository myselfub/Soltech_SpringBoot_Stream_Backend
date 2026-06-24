package kr.co.soltech.groupware.msg.presentation.dto;

import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.msg.application.dto.MsgUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메세지 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MsgUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 언어
	 */
	@Size(min = 1, max = 5, message = "VALID_0002")
	private String lang;

	/***
	 * 메세지 분류
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String clsf;

	/***
	 * 메세지 코드
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String code;

	/***
	 * 메세지 명
	 */
	@Size(min = 1, max = 50, message = "VALID_0002")
	private String name;

	/***
	 * 메세지 내용
	 */
	@Size(max = 400, message = "VALID_0002")
	private String content;

	/***
	 * 메세지 사용자정의 값1
	 */
	@Size(max = 100, message = "VALID_0002")
	private String userDefValue1;

	/***
	 * 메세지 사용자정의 값2
	 */
	@Size(max = 100, message = "VALID_0002")
	private String userDefValue2;

	/***
	 * 메세지 사용자정의 값3
	 */
	@Size(max = 100, message = "VALID_0002")
	private String userDefValue3;

	/***
	 * 메세지 사용자정의 값4
	 */
	@Size(max = 100, message = "VALID_0002")
	private String userDefValue4;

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
	 * {@link MsgUpsertRequest} to {@link MsgUpsertCommand}
	 * 
	 * @return 메세지 등록/수정 Command DTO 레코드
	 */
	public MsgUpsertCommand toCommand() {
		return MsgUpsertCommand.builder().msgLang(lang).msgClsf(clsf).msgCd(code).msgNm(name).msgCn(content)
				.msgUserDfnVl1(userDefValue1).msgUserDfnVl2(userDefValue2).msgUserDfnVl3(userDefValue3)
				.msgUserDfnVl4(userDefValue4).build();
	}
}