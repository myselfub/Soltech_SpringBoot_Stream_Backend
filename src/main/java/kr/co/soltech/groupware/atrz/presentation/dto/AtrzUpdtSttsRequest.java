package kr.co.soltech.groupware.atrz.presentation.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 상태 수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzUpdtSttsRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	@Size(max = 10, message = "VALID_0002")
	private String docNo;

	/***
	 * 결재자 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String aprvrId;

	/***
	 * 결재 일시
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String atrzDate;

	/***
	 * 결재 상태 구분 코드
	 */
	@Size(max = 20, message = "VALID_0002")
	private String sttsSeCode;

	/***
	 * 수정 일시
	 */
	private String modifyDate;

	/***
	 * 수정자 ID
	 */
	private String modifyId;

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
		this.atrzDate = atrzDate == null ? "" : SoltechUtils.parseDateToString(atrzDate, "yyyyMMdd HHmmss");
	}

	/***
	 * {@link AtrzUpdtSttsRequest} to {@link AtrzUpsertCommand}
	 * 
	 * @return 결재 상태 수정 Command DTO 레코드
	 */
	public AtrzUpdtSttsCommand toCommand() {
		return AtrzUpdtSttsCommand.builder().docNo(docNo).aprvrId(aprvrId).atrzDt(atrzDate).atrzSttsSeCd(sttsSeCode)
				.mdfcnDt(modifyDate).mdfrId(modifyId).build();
	}
}