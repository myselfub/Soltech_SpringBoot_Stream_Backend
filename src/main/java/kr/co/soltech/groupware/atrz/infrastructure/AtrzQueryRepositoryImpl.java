package kr.co.soltech.groupware.atrz.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.application.repository.AtrzQueryRepository;
import kr.co.soltech.groupware.atrz.infrastructure.persistence.AtrzJpaRepository;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzQueryRepositoryImpl implements AtrzQueryRepository {
	/***
	 * 결재 JPA 레파지토리
	 */
	private final AtrzJpaRepository atrzJpaRepository;

	/***
	 * 결재 목록 조회
	 */
	@Override
	public Page<AtrzResponse> srchAtrz(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		return atrzJpaRepository.srchAtrz(dto, pageable);
	}

	/***
	 * 결재 상세 조회
	 */
	@Override
	public AtrzResponse findAtrz(AtrzFindQuery dto) throws Exception {
		return atrzJpaRepository.findAtrz(dto);
	}

	/***
	 * 신규 등록시 다음으로 등록 될 문서 번호 조회
	 */
	@Override
	public String findMaxDocNo(String year) throws Exception {
		return atrzJpaRepository.findMaxDocNo(year);
	}

	/***
	 * 결재 완료 목록 조회
	 */
	@Override
	public Page<AtrzResponse> srchAtrzCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		return atrzJpaRepository.srchAtrzCmptn(dto, pageable);
	}

	/***
	 * 결재 미완료 목록 조회
	 */
	@Override
	public Page<AtrzResponse> srchAtrzUnCmptn(AtrzSrchQuery dto, Pageable pageable) throws Exception {
		return atrzJpaRepository.srchAtrzUnCmptn(dto, pageable);
	}
}