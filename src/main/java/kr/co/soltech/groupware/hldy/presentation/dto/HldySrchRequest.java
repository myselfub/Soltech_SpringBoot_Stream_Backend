package kr.co.soltech.groupware.hldy.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 휴일 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HldySrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	private String ymd;

	/***
	 * 휴일 일자 순번
	 */
	private int sequnce;

	/***
	 * 휴일 명
	 */
	private String name;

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
	}

	/***
	 * {@link HldySrchRequest} to {@link HldySrchQuery}
	 * 
	 * @return 휴일 목록 조회 Query DTO 레코드
	 */
	public HldySrchQuery toQuery() {
		return HldySrchQuery.builder().hldyYmd(ymd).hldyYmdSn(sequnce).hldyNm(name).build();
	}
}