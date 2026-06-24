package kr.co.soltech.groupware.atdc.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 근태 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtdcFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 근태 사용자 ID
	 */
	@NotBlank
	private String userId;

	/***
	 * 근태 일자
	 */
	@NotBlank
	private String ymd;

	/***
	 * 근태 시각
	 */
	@NotBlank
	private String time;

	/***
	 * 근태 구분 코드
	 */
	@NotBlank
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
	 * {@link AtdcFindRequest} to {@link AtdcFindQuery}
	 * 
	 * @return 근태 상세 조회 Query DTO 레코드
	 */
	public AtdcFindQuery toQuery() {
		return AtdcFindQuery.builder().atdcUserId(userId).atdcYmd(ymd).atdcTm(time).atdcSeCd(seCode).build();
	}
}