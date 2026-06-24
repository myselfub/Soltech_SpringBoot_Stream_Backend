package kr.co.soltech.groupware.hldy.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyResponse;

/***
 * 휴일 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomHldyJpaQueryRepository {
	/***
	 * 휴일 목록 조회
	 * 
	 * @param dto      : 휴일 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 휴일 목록
	 * @throws Exception
	 */
	public Page<HldyResponse> srchHldy(HldySrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 휴일 상세 조회
	 * 
	 * @param dto : 휴일 상세 조회 Query DTO 레코드
	 * @return 휴일 상세
	 * @throws Exception
	 */
	public HldyResponse findHldy(HldyFindQuery dto) throws Exception;
}