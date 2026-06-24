package kr.co.soltech.groupware.cmmncdclsf.presentation.dto;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 공통코드 분류 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CmmnCdClsfSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	private String id;

	/***
	 * 공통코드 분류 명
	 */
	private String name;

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
	 * {@link CmmnCdClsfSrchRequest} to {@link CmmnCdClsfSrchQuery}
	 * 
	 * @return 공통코드 목록 조회 Query DTO 레코드
	 */
	public CmmnCdClsfSrchQuery toQuery() {
		return CmmnCdClsfSrchQuery.builder().cmmnCdClsfId(id).cmmnCdClsfNm(name).build();
	}
}