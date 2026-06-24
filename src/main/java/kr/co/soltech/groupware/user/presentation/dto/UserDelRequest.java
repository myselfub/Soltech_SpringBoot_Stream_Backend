package kr.co.soltech.groupware.user.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.user.application.dto.UserDelCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 사용자 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 ID
	 */
	@NotBlank
	private String id;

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
	 * {@link UserDelRequest} to {@link UserDelCommand}
	 * 
	 * @return 사용자 삭제 Command DTO 레코드
	 */
	public UserDelCommand toCommand() {
		return UserDelCommand.builder().userId(id).build();
	}
}