package kr.co.soltech.groupware.menu.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.menu.application.dto.MenuUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메뉴 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메뉴 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 메뉴 명
	 */
	@Size(min = 1, max = 40, message = "VALID_0002")
	private String name;

	/***
	 * 메뉴 설명
	 */
	@Size(max = 200, message = "VALID_0002")
	private String explan;

	/***
	 * 메뉴 URL
	 */
	@Size(max = 100, message = "VALID_0002")
	private String url;

	/***
	 * 상위 메뉴 ID
	 */
	@Size(max = 10, message = "VALID_0002")
	private String upperId;

	/***
	 * 메뉴 깊이
	 */
	@Digits(integer = 4, fraction = 0, message = "VALID_0002")
	private int depth;

	/***
	 * 메뉴 API 여부
	 */
	private YesNoTypeEnum apiYn;

	/***
	 * 메뉴 팝업 여부
	 */
	private YesNoTypeEnum popupYn;

	/***
	 * 메뉴 사용자정의 값
	 */
	@Size(max = 200, message = "VALID_0002")
	private String userDefValue;

	/***
	 * 메뉴 시작 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String beginYmd;

	/***
	 * 메뉴 종료 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String endYmd;

	/***
	 * 메뉴 순번
	 */
	@Size(min = 1, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String sequnce;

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
		this.beginYmd = beginYmd == null ? "" : SoltechUtils.parseDateToString(beginYmd, "yyyyMMdd");
		this.endYmd = endYmd == null ? "" : SoltechUtils.parseDateToString(endYmd, "yyyyMMdd");
	}

	/***
	 * {@link MenuUpsertRequest} to {@link MenuUpsertCommand}
	 * 
	 * @return 메뉴 등록/수정 Command DTO 레코드
	 */
	public MenuUpsertCommand toCommand() {
		return MenuUpsertCommand.builder().menuId(id).menuNm(name).menuExpln(explan).menuUrl(url).upMenuId(upperId)
				.menuDpth(depth).menuApiYn(apiYn).menuPopupYn(popupYn).menuUserDfnVl(userDefValue).menuBgngYmd(beginYmd)
				.menuEndYmd(endYmd).menuSn(sequnce).build();
	}
}