package kr.co.soltech.groupware.atrz.frm.presentation.dto;

import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 양식 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzFrmSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 구분 코드
	 */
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
	}

	/***
	 * {@link AtrzFrmSrchRequest} to {@link AtrzFrmSrchQuery}
	 * 
	 * @return 결재 양식 목록 조회 Query DTO 레코드
	 */
	public AtrzFrmSrchQuery toQuery() {
		return AtrzFrmSrchQuery.builder().docSeCd(seCode).build();
	}
}