package kr.co.soltech.groupware.atrz.opnn.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnFindQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.repository.AtrzOpnnQueryRepository;
import kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence.AtrzOpnnJpaRepository;
import kr.co.soltech.groupware.atrz.opnn.presentation.dto.AtrzOpnnResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 의견 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzOpnnQueryRepositoryImpl implements AtrzOpnnQueryRepository {
	/***
	 * 결재 의견 JPA 레파지토리
	 */
	private final AtrzOpnnJpaRepository atrzOpnnJpaRepository;

	/***
	 * 결재 의견 목록 조회
	 */
	@Override
	public Page<AtrzOpnnResponse> srchAtrzOpnn(AtrzOpnnSrchQuery dto, Pageable pageable) throws Exception {
		return atrzOpnnJpaRepository.srchAtrzOpnn(dto, pageable);
	}

	/***
	 * 결재 의견 상세 조회
	 */
	@Override
	public AtrzOpnnResponse findAtrzOpnn(AtrzOpnnFindQuery dto) throws Exception {
		return atrzOpnnJpaRepository.findAtrzOpnn(dto);
	}

}