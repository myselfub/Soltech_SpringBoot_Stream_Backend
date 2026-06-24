package kr.co.soltech.groupware.atrz.opnn.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnDelCommand;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnUpsertCommand;
import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;

/***
 * 결재 의견 매퍼 클래스
 */
@Component
public class AtrzOpnnMapper {
	/***
	 * {@link AtrzOpnnSrchQuery} to {@link AtrzOpnnEntity}
	 * 
	 * @param dto : 결재 의견 목록 조회 Query DTO 레코드
	 * @return 결재 의견 엔티티 클래스
	 */
	public AtrzOpnnEntity of(AtrzOpnnSrchQuery dto) {
		return AtrzOpnnEntity.builder().opnnId(dto.opnnId()).opnnUpId(dto.opnnUpId()).docNo(dto.docNo())
				.opnnCn(dto.opnnCn()).build();
	}

	/***
	 * {@link AtrzOpnnFindQuery} to {@link AtrzOpnnEntity}
	 * 
	 * @param dto : 결재 의견 상세 조회 Query DTO 레코드
	 * @return 결재 의견 엔티티 클래스
	 */
	public AtrzOpnnEntity of(AtrzOpnnFindQuery dto) {
		return AtrzOpnnEntity.builder().opnnId(dto.opnnId()).rgtrId(dto.rgtrId()).build();
	}

	/***
	 * {@link AtrzOpnnUpsertCommand} to {@link AtrzOpnnEntity}
	 * 
	 * @param dto : 결재 의견 등록/수정 Command DTO 레코드
	 * @return 결재 의견 엔티티 클래스
	 */
	public AtrzOpnnEntity of(AtrzOpnnUpsertCommand dto) {
		return AtrzOpnnEntity.builder().opnnId(dto.opnnId()).opnnUpId(dto.opnnUpId()).docNo(dto.docNo())
				.opnnCn(dto.opnnCn()).build();
	}

	/***
	 * {@link AtrzOpnnDelCommand} to {@link AtrzOpnnEntity}
	 * 
	 * @param dto : 결재 의견 삭제 Command DTO 레코드
	 * @return 결재 의견 엔티티 클래스
	 */
	public AtrzOpnnEntity of(AtrzOpnnDelCommand dto) {
		return AtrzOpnnEntity.builder().opnnId(dto.opnnId()).build();
	}
}