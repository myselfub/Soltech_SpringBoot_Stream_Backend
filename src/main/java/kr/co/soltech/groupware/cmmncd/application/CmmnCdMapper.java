package kr.co.soltech.groupware.cmmncd.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdDelCommand;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdUpsertCommand;
import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;
import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdId;

/***
 * 공통코드 매퍼 클래스
 * <p>
 * DTO(외부 서비스 전달용)나 Entity(DB 영속성), Model(서비스 계층, 비즈니스 로직 포함)간 변환
 * </p>
 */
@Component
public class CmmnCdMapper {
	/***
	 * {@link CmmnCdSrchQuery} to {@link CmmnCdEntity}
	 * 
	 * @param dto 공통코드 목록 조회 Query DTO ({@link CmmnCdSrchQuery})
	 * @return 공통코드 엔티티 ({@link CmmnCdEntity})
	 */
	public CmmnCdEntity of(CmmnCdSrchQuery dto) {
		return CmmnCdEntity.builder().id(new CmmnCdId(dto.cmmnCdClsfId(), dto.cmmnCdId())).cmmnCdNm(dto.cmmnCdNm())
				.cmmnCdUpClsfId(dto.cmmnCdUpClsfId()).cmmnCdUpId(dto.cmmnCdUpId())
				.cmmnCdUserDfnVl1(dto.cmmnCdUserDfnVl1()).cmmnCdUserDfnVl2(dto.cmmnCdUserDfnVl2())
				.cmmnCdUserDfnVl3(dto.cmmnCdUserDfnVl3()).build();
	}

	/***
	 * {@link CmmnCdFindQuery} to {@link CmmnCdEntity}
	 * 
	 * @param dto 공통코드 상세 조회 Query DTO ({@link CmmnCdFindQuery})
	 * @return 공통코드 엔티티 ({@link CmmnCdEntity})
	 */
	public CmmnCdEntity of(CmmnCdFindQuery dto) {
		return CmmnCdEntity.builder().id(new CmmnCdId(dto.cmmnCdClsfId(), dto.cmmnCdId())).build();
	}

	/***
	 * {@link CmmnCdUpsertCommand} to {@link CmmnCdEntity}
	 * 
	 * @param dto 공통코드 등록/수정 Command DTO ({@link CmmnCdUpsertCommand})
	 * @return 공통코드 엔티티 ({@link CmmnCdEntity})
	 */
	public CmmnCdEntity of(CmmnCdUpsertCommand dto) {
		return CmmnCdEntity.builder().id(new CmmnCdId(dto.cmmnCdClsfId(), dto.cmmnCdId())).cmmnCdNm(dto.cmmnCdNm())
				.cmmnCdExpln(dto.cmmnCdExpln()).cmmnCdUpClsfId(dto.cmmnCdUpClsfId()).cmmnCdUpId(dto.cmmnCdUpId())
				.cmmnCdUserDfnVl1(dto.cmmnCdUserDfnVl1()).cmmnCdUserDfnVl2(dto.cmmnCdUserDfnVl2())
				.cmmnCdUserDfnVl3(dto.cmmnCdUserDfnVl3()).build();
	}

	/***
	 * {@link CmmnCdDelCommand} to {@link CmmnCdEntity}
	 * 
	 * @param dto 공통코드 삭제 Command DTO ({@link CmmnCdDelCommand})
	 * @return 공통코드 엔티티 ({@link CmmnCdEntity})
	 */
	public CmmnCdEntity of(CmmnCdDelCommand dto) {
		return CmmnCdEntity.builder().id(new CmmnCdId(dto.cmmnCdClsfId(), dto.cmmnCdId())).build();
	}
}