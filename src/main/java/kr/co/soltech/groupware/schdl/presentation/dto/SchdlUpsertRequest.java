package kr.co.soltech.groupware.schdl.presentation.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.schdl.application.dto.SchdlUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 일정 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchdlUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 일정 ID
	 */
	@Size(max = 20, message = "VALID_0002")
	private String id;

	/***
	 * 일정 사용자 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String userId;

	/***
	 * 일정 구분 코드
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String seCode;

	/***
	 * 일정 제목
	 */
	@Size(min = 1, max = 100, message = "VALID_0002")
	private String title;

	/***
	 * 일정 내용
	 */
	@Size(max = 500, message = "VALID_0002")
	private String content;

	/***
	 * 일정 시작 일시
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	// @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}", message =
	// "VALID_0003")
	private String beginDate;

	/***
	 * 일정 종료 일시
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	// @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}", message =
	// "VALID_0003")
	private String endDate;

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
		this.endDate = endDate == null ? "" : SoltechUtils.parseDateToString(endDate, "yyyyMMdd HHmmss");
		this.beginDate = beginDate == null ? "" : SoltechUtils.parseDateToString(beginDate, "yyyyMMdd HHmmss");
	}

	/***
	 * {@link SchdlUpsertRequest} to {@link SchdlUpsertCommand}
	 * 
	 * @return 일정 등록/수정 Command DTO 레코드
	 */
	public SchdlUpsertCommand toCommand() {
		return SchdlUpsertCommand.builder().schdlId(id).schdlUserId(userId).schdlSeCd(seCode).schdlTtl(title)
				.schdlCn(content).schdlBgngDt(beginDate).schdlEndDt(endDate).schdlRlsYn(releaseYn).build();
	}
}