package kr.co.soltech.groupware.menu.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.menu.application.dto.MenuDelCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메뉴 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메뉴 ID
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
	 * {@link MenuDelRequest} to {@link MenuDelCommand}
	 * 
	 * @return 메뉴 삭제 Command DTO 레코드
	 */
	public MenuDelCommand toCommand() {
		return MenuDelCommand.builder().menuId(id).build();
	}
}