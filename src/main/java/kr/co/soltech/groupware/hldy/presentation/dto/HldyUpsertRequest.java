package kr.co.soltech.groupware.hldy.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import kr.co.soltech.groupware.hldy.application.dto.HldyUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 휴일 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HldyUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	private String ymd;

	/***
	 * 휴일 일자 순번
	 */
	@Size(min = 1, max = 4, message = "VALID_0002")
	@Digits(integer = 4, fraction = 0, message = "VALID_0002")
	private int sequnce;

	/***
	 * 휴일 명
	 */
	@Size(max = 50, message = "VALID_0002")
	private String name;

	/***
	 * 휴일 비고
	 */
	@Size(max = 400, message = "VALID_0002")
	private String remark;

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
	 * {@link HldyUpsertRequest} to {@link HldyUpsertCommand}
	 * 
	 * @return 휴일 등록/수정 Command DTO 레코드
	 */
	public HldyUpsertCommand toCommand() {
		return HldyUpsertCommand.builder().hldyYmd(ymd).hldyYmdSn(sequnce).hldyNm(name).hldyRmrk(remark).build();
	}
}