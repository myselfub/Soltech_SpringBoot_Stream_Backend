package kr.co.soltech.groupware.cmmncd.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@NotBlank
	private String clsfId;

	/***
	 * 공통코드 ID
	 */
	@NotBlank
	private String id;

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
	 * {@link CmmnCdFindRequest} to {@link CmmnCdFindQuery}
	 * 
	 * @return 공통코드 상세 조회 Query DTO 레코드
	 */
	public CmmnCdFindQuery toQuery() {
		return CmmnCdFindQuery.builder().cmmnCdClsfId(clsfId).cmmnCdId(id).build();
	}
}