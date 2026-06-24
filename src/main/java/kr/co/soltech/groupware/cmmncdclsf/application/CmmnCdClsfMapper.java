package kr.co.soltech.groupware.cmmncdclsf.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfDelCommand;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfUpsertCommand;
import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;

/***
 * 공통코드 분류 매퍼 클래스
 */
@Component
public class CmmnCdClsfMapper {
	/***
	 * {@link CmmnCdClsfSrchQuery} to {@link CmmnCdClsfEntity}
	 * 
	 * @param dto : 공통코드 분류 목록 조회 Query DTO 레코드
	 * @return 공통코드 분류 엔티티 클래스
	 */
	public CmmnCdClsfEntity of(CmmnCdClsfSrchQuery dto) {
		return CmmnCdClsfEntity.builder().cmmnCdClsfId(dto.cmmnCdClsfId()).cmmnCdClsfNm(dto.cmmnCdClsfNm()).build();
	}

	/***
	 * {@link CmmnCdClsfFindQuery} to {@link CmmnCdClsfEntity}
	 * 
	 * @param dto : 공통코드 분류 상세 조회 Query DTO 레코드
	 * @return 공통코드 분류 엔티티 클래스
	 */
	public CmmnCdClsfEntity of(CmmnCdClsfFindQuery dto) {
		return CmmnCdClsfEntity.builder().cmmnCdClsfId(dto.cmmnCdClsfId()).build();
	}

	/***
	 * {@link CmmnCdClsfUpsertCommand} to {@link CmmnCdClsfEntity}
	 * 
	 * @param dto : 공통코드 분류 등록/수정 Command DTO 레코드
	 * @return 공통코드 분류 엔티티 클래스
	 */
	public CmmnCdClsfEntity of(CmmnCdClsfUpsertCommand dto) {
		return CmmnCdClsfEntity.builder().cmmnCdClsfId(dto.cmmnCdClsfId()).cmmnCdClsfNm(dto.cmmnCdClsfNm())
				.cmmnCdClsfExpln(dto.cmmnCdClsfExpln()).cmmnCdClsfUserDfnVl1(dto.cmmnCdClsfUserDfnVl1()).build();
	}

	/***
	 * {@link CmmnCdClsfDelCommand} to {@link CmmnCdClsfEntity}
	 * 
	 * @param dto : 공통코드 분류 삭제 Command DTO 레코드
	 * @return 공통코드 분류 엔티티 클래스
	 */
	public CmmnCdClsfEntity of(CmmnCdClsfDelCommand dto) {
		return CmmnCdClsfEntity.builder().cmmnCdClsfId(dto.cmmnCdClsfId()).build();
	}
}