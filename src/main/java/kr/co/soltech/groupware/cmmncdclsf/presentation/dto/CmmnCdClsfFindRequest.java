package kr.co.soltech.groupware.cmmncdclsf.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 분류 상세 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdClsfFindRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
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
	 * {@link CmmnCdClsfFindRequest} to {@link CmmnCdClsfFindQuery}
	 * 
	 * @return 공통코드 상세 조회 Query DTO 레코드
	 */
	public CmmnCdClsfFindQuery toQuery() {
		return CmmnCdClsfFindQuery.builder().cmmnCdClsfId(id).build();
	}
}