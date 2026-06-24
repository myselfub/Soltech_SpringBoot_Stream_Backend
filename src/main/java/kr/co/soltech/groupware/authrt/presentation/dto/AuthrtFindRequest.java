package kr.co.soltech.groupware.authrt.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 권한 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthrtFindRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 구분 코드
	 */
	@NotBlank
	private String seCode;

	/***
	 * 메뉴 ID
	 */
	@NotBlank
	private String menuId;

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
	 * {@link AuthrtFindRequest} to {@link AuthrtFindQuery}
	 * 
	 * @return 권한 상세 조회 Query DTO 레코드
	 */
	public AuthrtFindQuery toQuery() {
		return AuthrtFindQuery.builder().authrtSeCd(seCode).menuId(menuId).build();
	}
}