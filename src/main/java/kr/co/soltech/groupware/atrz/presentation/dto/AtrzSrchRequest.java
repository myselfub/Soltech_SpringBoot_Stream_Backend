package kr.co.soltech.groupware.atrz.presentation.dto;

import jakarta.validation.constraints.Pattern;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzSrchRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	private String docNo;

	/***
	 * 문서 구분 코드
	 */
	private String seCode;

	/***
	 * 기안 시작 일자
	 */
	@Pattern(regexp = "^$|^[0-9]{8}$", message = "VALID_0003")
	private String drftBeginYmd;

	/***
	 * 기안 종료 일자
	 */
	@Pattern(regexp = "^$|^[0-9]{8}$", message = "VALID_0003")
	private String drftEndYmd;

	/***
	 * 기안자 ID
	 */
	private String drftrId;

	/***
	 * 문서 제목
	 */
	private String title;

	/***
	 * 결재 상태 구분 코드
	 */
	private String sttsSeCode;

	/***
	 * 결재자 ID
	 */
	private String aprvrId;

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
		this.drftBeginYmd = drftBeginYmd == null ? "" : SoltechUtils.parseDateToString(drftBeginYmd, "yyyyMMdd");
		this.drftEndYmd = drftEndYmd == null ? "" : SoltechUtils.parseDateToString(drftEndYmd, "yyyyMMdd");
	}

	/***
	 * {@link AtrzSrchRequest} to {@link AtrzSrchQuery}
	 * 
	 * @return 결재 목록 조회 Query DTO 레코드
	 */
	public AtrzSrchQuery toQuery() {
		return AtrzSrchQuery.builder().docNo(docNo).docSeCd(seCode).drftBgngYmd(drftBeginYmd).drftEndYmd(drftEndYmd)
				.drftrId(drftrId).docTtl(title).atrzSttsSeCd(sttsSeCode).aprvrId(aprvrId).build();
	}
}