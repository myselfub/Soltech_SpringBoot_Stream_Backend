package kr.co.soltech.groupware.menu.presentation.dto;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메뉴 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메뉴 ID
	 */
	private String id;

	/***
	 * 메뉴 명
	 */
	private String name;

	/***
	 * 메뉴 URL
	 */
	private String url;

	/***
	 * 메뉴 API 여부
	 */
	private YesNoTypeEnum apiYn;

	/***
	 * 메뉴 팝업 여부
	 */
	private YesNoTypeEnum popupYn;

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
	 * {@link MenuSrchRequest} to {@link MenuSrchQuery}
	 * 
	 * @return 메뉴 목록 조회 Query DTO 레코드
	 */
	public MenuSrchQuery toQuery() {
		return MenuSrchQuery.builder().menuId(id).menuNm(name).menuUrl(url).menuApiYn(apiYn).menuPopupYn(popupYn)
				.build();
	}
}