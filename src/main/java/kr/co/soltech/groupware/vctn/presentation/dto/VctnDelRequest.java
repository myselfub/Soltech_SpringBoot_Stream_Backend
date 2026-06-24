package kr.co.soltech.groupware.vctn.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.vctn.application.dto.VctnDelCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 휴가 삭제 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VctnDelRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴가 사용자 ID
	 */
	@NotBlank
	private String userId;

	/***
	 * 휴가 구분 코드
	 */
	@NotBlank
	private String seCode;

	/***
	 * 휴가 시작 일자
	 */
	@NotBlank
	private String beginYmd;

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
		this.beginYmd = beginYmd == null ? "" : SoltechUtils.parseDateToString(beginYmd, "yyyyMMdd");
	}

	/***
	 * {@link VctnDelRequest} to {@link VctnDelCommand}
	 * 
	 * @return 휴가 삭제 Command DTO 레코드
	 */
	public VctnDelCommand toCommand() {
		return VctnDelCommand.builder().vctnUserId(userId).vctnSeCd(seCode).vctnBgngYmd(beginYmd).build();
	}
}