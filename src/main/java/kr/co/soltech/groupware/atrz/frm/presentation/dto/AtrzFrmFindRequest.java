package kr.co.soltech.groupware.atrz.frm.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 양식 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzFrmFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 구분 코드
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
	}

	/***
	 * {@link AtrzFrmFindRequest} to {@link AtrzFrmFindQuery}
	 * 
	 * @return 결재 양식 상세 조회 Query DTO 레코드
	 */
	public AtrzFrmFindQuery toQuery() {
		return AtrzFrmFindQuery.builder().docSeCd(seCode).build();
	}
}