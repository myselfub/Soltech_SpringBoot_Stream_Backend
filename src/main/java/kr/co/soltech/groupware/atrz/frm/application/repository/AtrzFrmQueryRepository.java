package kr.co.soltech.groupware.atrz.frm.application.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmResponse;

/***
 * 결재 양식 Query 레포지토리 인터페이스
 */
public interface AtrzFrmQueryRepository {
	/***
	 * 결재 양식 목록 조회
	 * 
	 * @param dto      : 결재 양식 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 양식 목록
	 * @throws Exception
	 */
	public Slice<AtrzFrmResponse> srchAtrzFrm(AtrzFrmSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 결재 양식 상세 조회
	 * 
	 * @param dto : 결재 양식 상세 조회 Query DTO 레코드
	 * @return 결재 양식 상세
	 * @throws Exception
	 */
	public AtrzFrmResponse findAtrzFrm(AtrzFrmFindQuery dto) throws Exception;
}