package kr.co.soltech.groupware.atrz.opnn.presentation.dto;

import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 의견 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzOpnnSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	private String id;

	/***
	 * 의견 상위 ID
	 */
	private String upperId;

	/***
	 * 문서 번호
	 */
	private String docNo;

	/***
	 * 의견 내용
	 */
	private String content;

	/***
	 * 등록 일자
	 */
	private String date;

	/***
	 * 등록자 ID
	 */
	private String userId;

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
		this.date = date == null ? "" : SoltechUtils.parseDateToString(date, "yyyy-MM-dd HH:mm:ss");
	}

	/***
	 * {@link AtrzOpnnSrchRequest} to {@link AtrzOpnnSrchQuery}
	 * 
	 * @return 결재 의견 목록 조회 Query DTO 레코드
	 */
	public AtrzOpnnSrchQuery toQuery() {
		return AtrzOpnnSrchQuery.builder().opnnId(id).opnnUpId(upperId).docNo(docNo).opnnCn(content).regDt(date)
				.rgtrId(userId).build();
	}
}