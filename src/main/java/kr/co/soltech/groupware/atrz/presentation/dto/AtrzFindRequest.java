package kr.co.soltech.groupware.atrz.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzFindRequest implements BaseSerializer {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	@NotBlank
	private String docNo;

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
	}

	/***
	 * {@link AtrzFindRequest} to {@link AtrzFindQuery}
	 * 
	 * @return 결재 상세 조회 Query DTO 레코드
	 */
	public AtrzFindQuery toQuery() {
		return AtrzFindQuery.builder().docNo(docNo).aprvrId(aprvrId).build();
	}
}