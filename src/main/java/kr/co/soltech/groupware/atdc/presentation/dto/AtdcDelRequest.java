package kr.co.soltech.groupware.atdc.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atdc.application.dto.AtdcDelCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 근태 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtdcDelRequest implements BaseSerializer {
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
	 * {@link AtdcDelRequest} to {@link AtdcDelCommand}
	 * 
	 * @return 근태 삭제 Command DTO 레코드
	 */
	public AtdcDelCommand toCommand() {
		return AtdcDelCommand.builder().atdcUserId(userId).atdcYmd(ymd).atdcTm(time).atdcSeCd(seCode).build();
	}
}