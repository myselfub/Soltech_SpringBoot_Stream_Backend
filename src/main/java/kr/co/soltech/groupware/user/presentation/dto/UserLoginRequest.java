package kr.co.soltech.groupware.user.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 사용자 로그인 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginRequest implements BaseSerializer {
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
	 * 사용자 비밀번호
	 */
	@NotBlank
	private String password;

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
	 * {@link UserLoginRequest} to {@link UserFindCommand}
	 * 
	 * @return 사용자 상세 조회 Query DTO 레코드
	 */
	public UserFindQuery toQuery() {
		return UserFindQuery.builder().userId(id).build();
	}
}