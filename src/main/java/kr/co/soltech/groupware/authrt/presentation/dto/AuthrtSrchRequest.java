package kr.co.soltech.groupware.authrt.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 권한 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthrtSrchRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 구분 코드
	 */
	private String seCode;

	/***
	 * 메뉴 ID
	 */
	private String menuId;

	/***
	 * 권한 시작 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	private String beginYmd;

	/***
	 * 권한 종료 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	private String endYmd;

	/***
	 * 메소드 리스트
	 */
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
	 * {@link AuthrtSrchRequest} to {@link AuthrtSrchQuery}
	 * 
	 * @return 권한 목록 조회 Query DTO 레코드
	 */
	public AuthrtSrchQuery toQuery() {
		return AuthrtSrchQuery.builder().authrtSeCd(seCode).menuId(menuId).authrtBgngYmd(beginYmd).authrtEndYmd(endYmd)
				.mthdList(methodList).build();
	}
}