package kr.co.soltech.groupware.atdc.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atdc.application.dto.AtdcDelCommand;
import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcUpsertCommand;
import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import kr.co.soltech.groupware.atdc.domain.model.AtdcId;

/***
 * 근태 매퍼 클래스
 */
@Component
public class AtdcMapper {
	/***
	 * {@link AtdcSrchQuery} to {@link AtdcEntity}
	 * 
	 * @param dto : 근태 목록 조회 Query DTO 레코드
	 * @return 근태 엔티티 클래스
	 */
	public AtdcEntity of(AtdcSrchQuery dto) {
		return AtdcEntity.builder().id(new AtdcId(dto.atdcUserId(), dto.atdcYmd(), dto.atdcTm(), dto.atdcSeCd()))
				.build();
	}

	/***
	 * {@link AtdcFindQuery} to {@link AtdcEntity}
	 * 
	 * @param dto : 근태 상세 조회 Query DTO 레코드
	 * @return 근태 엔티티 클래스
	 */
	public AtdcEntity of(AtdcFindQuery dto) {
		return AtdcEntity.builder().id(new AtdcId(dto.atdcUserId(), dto.atdcYmd(), dto.atdcTm(), dto.atdcSeCd()))
				.build();
	}

	/***
	 * {@link AtdcUpsertCommand} to {@link AtdcEntity}
	 * 
	 * @param dto : 근태 등록/수정 Command DTO 레코드
	 * @return 근태 엔티티 클래스
	 */
	public AtdcEntity of(AtdcUpsertCommand dto) {
		return AtdcEntity.builder().id(new AtdcId(dto.atdcUserId(), dto.atdcYmd(), dto.atdcTm(), dto.atdcSeCd()))
				.build();
	}

	/***
	 * {@link AtdcDelCommand} to {@link AtdcEntity}
	 * 
	 * @param dto : 근태 삭제 Command DTO 레코드
	 * @return 근태 엔티티 클래스
	 */
	public AtdcEntity of(AtdcDelCommand dto) {
		return AtdcEntity.builder().id(new AtdcId(dto.atdcUserId(), dto.atdcYmd(), dto.atdcTm(), dto.atdcSeCd()))
				.build();
	}
}