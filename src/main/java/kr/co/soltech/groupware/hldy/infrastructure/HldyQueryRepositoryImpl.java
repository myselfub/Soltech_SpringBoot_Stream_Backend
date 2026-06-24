package kr.co.soltech.groupware.hldy.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.hldy.application.dto.HldyFindQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.application.repository.HldyQueryRepository;
import kr.co.soltech.groupware.hldy.infrastructure.persistence.HldyJpaRepository;
import kr.co.soltech.groupware.hldy.presentation.dto.HldyResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴일 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class HldyQueryRepositoryImpl implements HldyQueryRepository {
	/***
	 * 휴일 JPA 통합 레파지토리 인터페이스
	 */
	private final HldyJpaRepository hldyJpaRepository;

	/***
	 * 휴일 목록 조회
	 */
	@Override
	public Page<HldyResponse> srchHldy(HldySrchQuery dto, Pageable pageable) throws Exception {
		return hldyJpaRepository.srchHldy(dto, pageable);
	}

	/***
	 * 휴일 상세 조회
	 */
	@Override
	public HldyResponse findHldy(HldyFindQuery dto) throws Exception {
		return hldyJpaRepository.findHldy(dto);
	}
}