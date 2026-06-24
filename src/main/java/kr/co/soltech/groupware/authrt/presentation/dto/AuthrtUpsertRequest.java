package kr.co.soltech.groupware.authrt.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtUpsertCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 권한 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthrtUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 구분 코드
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String seCode;

	/***
	 * 메뉴 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String menuId;

	/***
	 * 권한 시작 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String beginYmd;

	/***
	 * 권한 종료 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String endYmd;

	/***
	 * 메소드 리스트
	 */
	@Size(max = 100, message = "VALID_0002")
	private String methodList;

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
		this.beginYmd = beginYmd == null ? "" : SoltechUtils.parseDateToString(beginYmd, "yyyy-MM-dd");
		this.endYmd = endYmd == null ? "" : SoltechUtils.parseDateToString(endYmd, "yyyy-MM-dd");
	}

	/***
	 * {@link AuthrtUpsertRequest} to {@link AuthrtUpsertCommand}
	 * 
	 * @return 권한 등록/수정 Command DTO 레코드
	 */
	public AuthrtUpsertCommand toCommand() {
		return AuthrtUpsertCommand.builder().authrtSeCd(seCode).menuId(menuId).authrtBgngYmd(beginYmd)
				.authrtEndYmd(endYmd).mthdList(methodList).build();
	}
}