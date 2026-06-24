package kr.co.soltech.groupware.atdc.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atdc.application.dto.AtdcFindQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atdc.application.repository.AtdcQueryRepository;
import kr.co.soltech.groupware.atdc.infrastructure.persistence.AtdcJpaRepository;
import kr.co.soltech.groupware.atdc.presentation.dto.AtdcResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 근태 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class AtdcQueryRepositoryImpl implements AtdcQueryRepository {
	/***
	 * 근태 JPA 통합 레파지토리 인터페이스
	 */
	private final AtdcJpaRepository atdcJpaRepository;
	// private final int FETCH_LIMIT = DatasConfig.getStreamingPagePerSize();

	/***
	 * 근태 목록 조회
	 */
	@Override
	public Page<AtdcResponse> srchAtdc(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		return atdcJpaRepository.srchAtdc(dto, pageable);
	}

	/***
	 * 근태 상세 조회
	 */
	@Override
	public AtdcResponse findAtdc(AtdcFindQuery dto) throws Exception {
		return atdcJpaRepository.findAtdc(dto);
	}

	/***
	 * 근태 정보 목록 조회
	 */
	@Override
	public Page<AtdcResponse> srchAtdcInfo(AtdcSrchQuery dto, Pageable pageable) throws Exception {
		return atdcJpaRepository.srchAtdcInfo(dto, pageable);
	}
}