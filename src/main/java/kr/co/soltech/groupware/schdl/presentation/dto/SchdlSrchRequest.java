package kr.co.soltech.groupware.schdl.presentation.dto;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 일정 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchdlSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 일정 ID
	 */
	private String id;

	/***
	 * 일정 사용자 ID
	 */
	private String userId;

	/***
	 * 일정 구분 코드
	 */
	private String seCode;

	/***
	 * 일정 제목
	 */
	private String title;

	/***
	 * 일정 내용
	 */
	private String content;

	/***
	 * 일정 시작 일시
	 */
	private String beginDate;

	/***
	 * 일정 공개 여부
	 */
	private YesNoTypeEnum releaseYn;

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
		this.beginDate = beginDate == null ? "" : SoltechUtils.parseDateToString(beginDate, "yyyyMMdd HHmmss");
	}

	/***
	 * {@link SchdlSrchRequest} to {@link SchdlSrchQuery}
	 * 
	 * @return 일정 목록 조회 Query DTO 레코드
	 */
	public SchdlSrchQuery toQuery() {
		return SchdlSrchQuery.builder().schdlId(id).schdlUserId(userId).schdlSeCd(seCode).schdlTtl(title)
				.schdlCn(content).schdlBgngDt(beginDate).schdlRlsYn(releaseYn).build();
	}
}