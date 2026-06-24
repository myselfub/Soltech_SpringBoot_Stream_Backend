package kr.co.soltech.groupware.atrz.presentation.dto;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.global.model.CustomDateSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 등록/수정 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzUpsertRequest implements BaseSerializer {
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
	 * 문서 구분 코드
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String seCode;

	/***
	 * 기안 일자
	 */
	@JsonSerialize(using = CustomDateSerializer.class)
	@Size(min = 8, max = 8, message = "VALID_0002")
	@Digits(integer = 8, fraction = 0, message = "VALID_0002")
	private String drftYmd;

	/***
	 * 기안자 ID
	 */
	@Size(min = 1, max = 20, message = "VALID_0002")
	private String drftrId;

	/***
	 * 문서 제목
	 */
	@Size(min = 1, max = 100, message = "VALID_0002")
	private String title;

	/***
	 * 결재 데이터
	 * 
	 * { atrz_user1(결재자1): { date: "", emp_no: empNo }, atrz_user2(결재자2): { date:
	 * "", emp_no: empNo }, ... rfrnc_user1(참조자1): { date: "", emp_no: empNo }, ...
	 * cprt_user1(협조자1): { date: "", emp_no: empNo }, ... content1(내용): content }
	 */
	private Map<String, Object> atrzData;

	/***
	 * 결재 상태 구분 코드
	 */
	@Size(max = 20, message = "VALID_0002")
	private String sttsSeCode;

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
		this.drftYmd = drftYmd == null ? "" : SoltechUtils.parseDateToString(drftYmd, "yyyyMMdd");
	}

	/***
	 * {@link AtrzUpsertRequest} to {@link AtrzUpsertCommand}
	 * 
	 * @return 결재 등록/수정 Command DTO 레코드
	 */
	public AtrzUpsertCommand toCommand() {
		return AtrzUpsertCommand.builder().docNo(docNo).docSeCd(seCode).drftYmd(drftYmd).drftrId(drftrId).docTtl(title)
				.atrzData(atrzData).atrzSttsSeCd(sttsSeCode).build();
	}

	/***
	 * {@link AtrzUpsertRequest} to {@link AtrzUpsertCommand}
	 * 
	 * @return 결재 등록/수정 Command DTO 레코드
	 */
	public AtrzUpsertCommand toCommand(List<MultipartFile> files) {
		return AtrzUpsertCommand.builder().docNo(docNo).docSeCd(seCode).drftYmd(drftYmd).drftrId(drftrId).docTtl(title)
				.atrzData(atrzData).atrzSttsSeCd(sttsSeCode).multipartFileList(files).build();
	}
}