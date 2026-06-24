package kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;

/***
 * 결재 의견 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomAtrzOpnnJpaQueryRepository {
	/***
	 * 결재 의견 목록 조회
	 * 
	 * @param dto      : 결재 의견 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 의견 목록
	 * @throws Exception
	 */
	public Page<AtrzOpnnResponse> srchAtrzOpnn(AtrzOpnnSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 결재 의견 상세 조회
	 * 
	 * @param dto : 결재 의견 상세 조회 Query DTO 레코드
	 * @return 결재 의견 상세
	 * @throws Exception
	 */
	public AtrzOpnnResponse findAtrzOpnn(AtrzOpnnFindQuery dto) throws Exception;
}