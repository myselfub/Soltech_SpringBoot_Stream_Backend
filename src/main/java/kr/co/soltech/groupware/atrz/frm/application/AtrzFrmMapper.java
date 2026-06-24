package kr.co.soltech.groupware.atrz.frm.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmDelCommand;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmUpsertCommand;
import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;

/***
 * 결재 양식 매퍼 클래스
 */
@Component
public class AtrzFrmMapper {
	/***
	 * {@link AtrzFrmSrchQuery} to {@link AtrzFrmEntity}
	 * 
	 * @param dto : 결재 양식 목록 조회 Query DTO 레코드
	 * @return 결재 양식 엔티티 클래스
	 */
	public AtrzFrmEntity of(AtrzFrmSrchQuery dto) {
		return AtrzFrmEntity.builder().docSeCd(dto.docSeCd()).build();
	}

	/***
	 * {@link AtrzFrmFindQuery} to {@link AtrzFrmEntity}
	 * 
	 * @param dto : 결재 양식 상세 조회 Query DTO 레코드
	 * @return 결재 양식 엔티티 클래스
	 */
	public AtrzFrmEntity of(AtrzFrmFindQuery dto) {
		return AtrzFrmEntity.builder().docSeCd(dto.docSeCd()).build();
	}

	/***
	 * {@link AtrzFrmUpsertCommand} to {@link AtrzFrmEntity}
	 * 
	 * @param dto : 결재 양식 등록/수정 Command DTO 레코드
	 * @return 결재 양식 엔티티 클래스
	 */
	public AtrzFrmEntity of(AtrzFrmUpsertCommand dto) {
		return AtrzFrmEntity.builder().docSeCd(dto.docSeCd()).atrzFrmData(dto.atrzFrmData()).build();
	}

	/***
	 * {@link AtrzFrmDelCommand} to {@link AtrzFrmEntity}
	 * 
	 * @param dto : 결재 양식 삭제 Command DTO 레코드
	 * @return 결재 양식 엔티티 클래스
	 */
	public AtrzFrmEntity of(AtrzFrmDelCommand dto) {
		return AtrzFrmEntity.builder().docSeCd(dto.docSeCd()).build();
	}
}