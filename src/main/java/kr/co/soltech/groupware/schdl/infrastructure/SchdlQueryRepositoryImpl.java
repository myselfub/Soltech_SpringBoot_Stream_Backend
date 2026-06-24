package kr.co.soltech.groupware.schdl.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.schdl.application.dto.SchdlFindQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.schdl.application.repository.SchdlQueryRepository;
import kr.co.soltech.groupware.schdl.infrastructure.persistence.SchdlJpaRepository;
import kr.co.soltech.groupware.schdl.presentation.dto.SchdlResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 일정 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class SchdlQueryRepositoryImpl implements SchdlQueryRepository {
	/***
	 * 일정 JPA 통합 레파지토리 인터페이스
	 */
	private final SchdlJpaRepository schdlJpaRepository;

	/***
	 * 일정 목록 조회
	 */
	@Override
	public Page<SchdlResponse> srchSchdl(SchdlSrchQuery dto, Pageable pageable) throws Exception {
		return schdlJpaRepository.srchSchdl(dto, pageable);
	}

	/***
	 * 일정 상세 조회
	 */
	@Override
	public SchdlResponse findSchdl(SchdlFindQuery dto) throws Exception {
		return schdlJpaRepository.findSchdl(dto);
	}
}