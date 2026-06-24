package kr.co.soltech.groupware.atdc.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.atdc.application.dto.AtdcUpsertCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 근태 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtdcUpsertRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 근태 사용자 ID
	 */
	@NotBlank
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String userId;

	/***
	 * 근태 일자
	 */
	@NotBlank
	@Size(min = 8, max = 8, message = "VALID_0002")
	private String ymd;

	/***
	 * 근태 시각
	 */
	@NotBlank
	@Size(min = 6, max = 8, message = "VALID_0002")
	private String time;

	/***
	 * 근태 구분 코드
	 */
	@NotBlank
	@Size(min = 1, max = 20, message = "VALID_0002")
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
	 * {@link AtdcUpsertRequest} to {@link AtdcUpsertCommand}
	 * 
	 * @return 근태 등록/수정 Command DTO 레코드
	 */
	public AtdcUpsertCommand toCommand() {
		return AtdcUpsertCommand.builder().atdcUserId(userId).atdcYmd(ymd).atdcTm(time).atdcSeCd(seCode).build();
	}
}