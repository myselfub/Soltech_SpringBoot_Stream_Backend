package kr.co.soltech.groupware.atrz.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;

/***
 * 결재 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomAtrzJpaQueryRepository {
	/***
	 * 결재 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrz(AtrzSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 결재 상세 조회
	 * 
	 * @param dto : 결재 상세 조회 Query DTO 레코드
	 * @return 결재 상세
	 * @throws Exception
	 */
	public AtrzResponse findAtrz(AtrzFindQuery dto) throws Exception;

	/***
	 * 신규 등록시 다음으로 등록 될 문서 번호 조회
	 * 
	 * @param year : prefix의 연도
	 * @return 문서 번호
	 * @throws Exception
	 */
	public String findMaxDocNo(String year) throws Exception;

	/***
	 * 결재 완료 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 완료 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrzCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 결재 미완료 목록 조회
	 * 
	 * @param dto      : 결재 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 미완료 목록
	 * @throws Exception
	 */
	public Page<AtrzResponse> srchAtrzUnCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception;
}