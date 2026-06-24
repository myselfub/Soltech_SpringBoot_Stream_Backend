package kr.co.soltech.groupware.atrz.opnn.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 결재 의견 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtrzOpnnFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	@NotBlank
	private String id;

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
	}

	/***
	 * {@link AtrzOpnnFindRequest} to {@link AtrzOpnnFindQuery}
	 * 
	 * @return 결재 의견 상세 조회 Query DTO 레코드
	 */
	public AtrzOpnnFindQuery toQuery() {
		return AtrzOpnnFindQuery.builder().opnnId(id).rgtrId(userId).build();
	}
}