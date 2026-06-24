package kr.co.soltech.groupware.atdc.application.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcResponse;

/***
 * 근태 Query 레포지토리 인터페이스
 * <p>
 * Query(R) 저장소 호출용
 * </p>
 */
public interface AtdcQueryRepository {
	/***
	 * 근태 목록 조회
	 * 
	 * @param dto      : 근태 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 근태 목록
	 * @throws Exception
	 */
	public Page<AtdcResponse> srchAtdc(AtdcSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 근태 상세 조회
	 * 
	 * @param dto : 근태 상세 조회 Query DTO 레코드
	 * @return 근태 상세
	 * @throws Exception
	 */
	public AtdcResponse findAtdc(AtdcFindQuery dto) throws Exception;

	/***
	 * 근태 정보 목록 조회
	 * 
	 * @param dto      : 근태 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 근태 정보 목록
	 * @throws Exception
	 */
	public Page<AtdcResponse> srchAtdcInfo(AtdcSrchQuery dto, Pageable pageable) throws Exception;
}