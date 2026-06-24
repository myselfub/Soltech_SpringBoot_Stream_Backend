package kr.co.soltech.groupware.hldy.presentation.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import kr.co.soltech.groupware.hldy.application.dto.HldyDelCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 휴일 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HldyDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@NotBlank
	private String ymd;

	/***
	 * 휴일 일자 순번
	 */
	@NotBlank
	private int sequnce;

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
	 * {@link HldyDelRequest} to {@link HldyDelCommand}
	 * 
	 * @return 휴일 삭제 Command DTO 레코드
	 */
	public HldyDelCommand toCommand() {
		return HldyDelCommand.builder().hldyYmd(ymd).hldyYmdSn(sequnce).build();
	}
}