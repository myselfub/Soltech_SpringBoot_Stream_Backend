package kr.co.soltech.groupware.schdl.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlResponse;

/***
 * 일정 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomSchdlJpaQueryRepository {
	/***
	 * 일정 목록 조회
	 * 
	 * @param dto      일정 목록 조회 조건 ({@link SchdlSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 일정 목록 ({@link SchdlResponse})
	 * @throws Exception
	 */
	public Page<SchdlResponse> srchSchdl(SchdlSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 일정 상세 조회
	 * 
	 * @param dto 일정 목록 조회 조건 ({@link SchdlFindQuery})
	 * @return 일정 상세 ({@link SchdlResponse})
	 * @throws Exception
	 */
	public SchdlResponse findSchdl(SchdlFindQuery dto) throws Exception;
}