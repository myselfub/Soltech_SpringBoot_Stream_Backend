package kr.co.soltech.groupware.hldy.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.hldy.application.dto.HldyDelCommand;
import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldyUpsertCommand;
import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;
import kr.co.soltech.groupware.hldy.domain.model.HldyId;

/***
 * 휴일 매퍼 클래스
 */
@Component
public class HldyMapper {
	/***
	 * {@link HldySrchQuery} to {@link HldyEntity}
	 * 
	 * @param dto : 휴일 목록 조회 Query DTO 레코드
	 * @return 휴일 엔티티 클래스
	 */
	public HldyEntity of(HldySrchQuery dto) {
		return HldyEntity.builder().id(new HldyId(dto.hldyYmd(), dto.hldyYmdSn())).hldyNm(dto.hldyNm()).build();
	}

	/***
	 * {@link HldyFindQuery} to {@link HldyEntity}
	 * 
	 * @param dto : 휴일 상세 조회 Query DTO 레코드
	 * @return 휴일 엔티티 클래스
	 */
	public HldyEntity of(HldyFindQuery dto) {
		return HldyEntity.builder().id(new HldyId(dto.hldyYmd(), dto.hldyYmdSn())).build();
	}

	/***
	 * {@link HldyUpsertCommand} to {@link HldyEntity}
	 * 
	 * @param dto : 휴일 등록/수정 Command DTO 레코드
	 * @return 휴일 엔티티 클래스
	 */
	public HldyEntity of(HldyUpsertCommand dto) {
		return HldyEntity.builder().id(new HldyId(dto.hldyYmd(), dto.hldyYmdSn())).hldyNm(dto.hldyNm())
				.hldyRmrk(dto.hldyRmrk()).build();
	}

	/***
	 * {@link HldyDelCommand} to {@link HldyEntity}
	 * 
	 * @param dto : 휴일 삭제 Command DTO 레코드
	 * @return 휴일 엔티티 클래스
	 */
	public HldyEntity of(HldyDelCommand dto) {
		return HldyEntity.builder().id(new HldyId(dto.hldyYmd(), dto.hldyYmdSn().intValue())).build();
	}
}