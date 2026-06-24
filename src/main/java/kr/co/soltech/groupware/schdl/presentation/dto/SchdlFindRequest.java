package kr.co.soltech.groupware.schdl.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 일정 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchdlFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 일정 ID
	 */
	@NotBlank
	private String id;

	/***
	 * 일정 사용자 ID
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
	 * {@link SchdlFindRequest} to {@link SchdlFindCommand}
	 * 
	 * @return 일정 상세 조회 Query DTO 레코드
	 */
	public SchdlFindQuery toQuery() {
		return SchdlFindQuery.builder().schdlId(id).schdlUserId(userId).build();
	}
}