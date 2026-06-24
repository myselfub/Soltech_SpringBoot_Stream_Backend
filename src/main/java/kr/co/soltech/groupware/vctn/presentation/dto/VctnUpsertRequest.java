package kr.co.soltech.groupware.vctn.presentation.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.vctn.application.dto.VctnUpsertCommand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 휴가 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VctnUpsertRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴가 사용자 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String userId;

	/***
	 * 휴가 구분 코드
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String seCode;

	/***
	 * 휴가 시작 일자
	 */
	@Pattern(regexp = "^$|^[0-9]{8}$", message = "VALID_0003")
	private String beginYmd;

	/***
	 * 휴가 종료 일자
	 */
	@Pattern(regexp = "^$|^[0-9]{8}$", message = "VALID_0003")
	private String endYmd;

	/***
	 * 휴가 사용 수
	 */
	@Digits(integer = 3, fraction = 3, message = "VALID_0002")
	private BigDecimal useCount;

	/***
	 * 결재 문서 번호
	 */
	@Size(max = 10, message = "VALID_0002")
	private String docNo;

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
		this.endYmd = endYmd == null ? "" : SoltechUtils.parseDateToString(endYmd, "yyyyMMdd");
	}

	/***
	 * {@link VctnUpsertRequest} to {@link VctnUpsertCommand}
	 * 
	 * @return 휴가 등록/수정 Command DTO 레코드
	 */
	public VctnUpsertCommand toCommand() {
		return VctnUpsertCommand.builder().vctnUserId(userId).vctnSeCd(seCode).vctnBgngYmd(beginYmd)
				.vctnUseCnt(useCount).atrzDocNo(docNo).build();
	}
}