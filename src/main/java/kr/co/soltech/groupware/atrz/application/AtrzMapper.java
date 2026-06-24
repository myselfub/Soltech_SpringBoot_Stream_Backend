
package kr.co.soltech.groupware.atrz.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atrz.application.dto.AtrzDelCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;

/***
 * 결재 매퍼 클래스
 */
@Component
public class AtrzMapper {
	/***
	 * {@link AtrzSrchQuery} to {@link AtrzEntity}
	 * 
	 * @param dto : 결재 목록 조회 Query DTO 레코드
	 * @return 결재 엔티티 클래스
	 */
	public AtrzEntity of(AtrzSrchQuery dto) {
		return AtrzEntity.builder().docNo(dto.docNo()).docSeCd(dto.docSeCd()).drftrId(dto.drftrId())
				.docTtl(dto.docTtl()).atrzSttsSeCd(dto.atrzSttsSeCd()).build();
	}

	/***
	 * {@link AtrzFindQuery} to {@link AtrzEntity}
	 * 
	 * @param dto : 결재 상세 조회 Query DTO 레코드
	 * @return 결재 엔티티 클래스
	 */
	public AtrzEntity of(AtrzFindQuery dto) {
		return AtrzEntity.builder().docNo(dto.docNo()).build();
	}

	/***
	 * {@link AtrzUpsertCommand} to {@link AtrzEntity}
	 * 
	 * @param dto : 결재 등록/수정 Command DTO 레코드
	 * @return 결재 엔티티 클래스
	 */
	public AtrzEntity of(AtrzUpsertCommand dto) {
		return AtrzEntity.builder().docNo(dto.docNo()).docSeCd(dto.docSeCd()).drftYmd(dto.drftYmd())
				.drftrId(dto.drftrId()).docTtl(dto.docTtl()).atrzData(dto.atrzData()).atrzSttsSeCd(dto.atrzSttsSeCd())
				.build();
	}

	/***
	 * {@link AtrzDelCommand} to {@link AtrzEntity}
	 * 
	 * @param dto : 결재 삭제 Command DTO 레코드
	 * @return 결재 엔티티 클래스
	 */
	public AtrzEntity of(AtrzDelCommand dto) {
		return AtrzEntity.builder().docNo(dto.docNo()).drftrId(dto.drftrId()).build();
	}
}