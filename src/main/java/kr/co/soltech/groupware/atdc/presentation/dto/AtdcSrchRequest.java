package kr.co.soltech.groupware.atdc.presentation.dto;

import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 근태 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtdcSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 근태 사용자 ID
	 */
	private String userId;

	/***
	 * 근태 일자
	 */
	private String ymd;

	/***
	 * 근태 시각
	 */
	private String time;

	/***
	 * 근태 구분 코드
	 */
	private String seCode;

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
		this.ymd = ymd == null ? "" : SoltechUtils.parseDateToString(ymd, "yyyyMMdd");
		this.time = time == null ? "" : SoltechUtils.parseDateToString(time, "HHmmss");
	}

	/***
	 * {@link AtdcSrchRequest} to {@link AtdcSrchQuery}
	 * 
	 * @return 근태 목록 조회 Query DTO 레코드
	 */
	public AtdcSrchQuery toQuery() {
		return AtdcSrchQuery.builder().atdcUserId(userId).atdcYmd(ymd).atdcTm(time).atdcSeCd(seCode).build();
	}
}