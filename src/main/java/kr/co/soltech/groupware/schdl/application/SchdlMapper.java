package kr.co.soltech.groupware.schdl.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.schdl.application.dto.SchdlDelCommand;
import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlUpsertCommand;
import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;

/***
 * 일정 매퍼 클래스
 */
@Component
public class SchdlMapper {
	/***
	 * {@link SchdlSrchQuery} to {@link SchdlEntity}
	 * 
	 * @param dto 일정 목록 조회 Query DTO ({@link SchdlSrchQuery})
	 * @return 일정 엔티티 ({@link SchdlEntity})
	 */
	public SchdlEntity of(SchdlSrchQuery dto) {
		return SchdlEntity.builder().schdlId(dto.schdlId()).schdlUserId(dto.schdlUserId()).schdlSeCd(dto.schdlSeCd())
				.schdlTtl(dto.schdlTtl()).schdlCn(dto.schdlCn())
				.schdlBgngDt(SoltechUtils.parseDateTime(dto.schdlBgngDt())).schdlRlsYn(dto.schdlRlsYn()).build();
	}

	/***
	 * {@link SchdlFindQuery} to {@link SchdlEntity}
	 * 
	 * @param dto 일정 상세 조회 Query DTO ({@link SchdlFindQuery})
	 * @return 일정 엔티티 ({@link SchdlEntity})
	 */
	public SchdlEntity of(SchdlFindQuery dto) {
		return SchdlEntity.builder().schdlId(dto.schdlId()).build();
	}

	/***
	 * {@link SchdlUpsertCommand} to {@link SchdlEntity}
	 * 
	 * @param dto 일정 등록/수정 Command DTO ({@link SchdlUpsertCommand})
	 * @return 일정 엔티티 ({@link SchdlEntity})
	 */
	public SchdlEntity of(SchdlUpsertCommand dto) {
		return SchdlEntity.builder().schdlId(dto.schdlId()).schdlUserId(dto.schdlUserId()).schdlSeCd(dto.schdlSeCd())
				.schdlTtl(dto.schdlTtl()).schdlCn(dto.schdlCn())
				.schdlBgngDt(SoltechUtils.parseDateTime(dto.schdlBgngDt()))
				.schdlEndDt(SoltechUtils.parseDateTime(dto.schdlEndDt())).schdlRlsYn(dto.schdlRlsYn()).build();
	}

	/***
	 * {@link SchdlDelCommand} to {@link SchdlEntity}
	 * 
	 * @param dto 일정 삭제 Command DTO ({@link SchdlDelCommand})
	 * @return 일정 엔티티 ({@link SchdlEntity})
	 */
	public SchdlEntity of(SchdlDelCommand dto) {
		return SchdlEntity.builder().schdlId(dto.schdlId()).build();
	}
}