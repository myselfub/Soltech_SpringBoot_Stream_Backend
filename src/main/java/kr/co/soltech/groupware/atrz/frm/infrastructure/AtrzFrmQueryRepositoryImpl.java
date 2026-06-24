package kr.co.soltech.groupware.atrz.frm.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.application.repository.AtrzFrmQueryRepository;
import kr.co.soltech.groupware.atrz.frm.infrastructure.persistence.AtrzFrmJpaRepository;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 양식 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzFrmQueryRepositoryImpl implements AtrzFrmQueryRepository {
	/***
	 * 결재 양식 JPA 레파지토리
	 */
	private final AtrzFrmJpaRepository atrzFrmJpaRepository;

	/***
	 * 결재 양식 목록 조회
	 */
	@Override
	public Slice<AtrzFrmResponse> srchAtrzFrm(AtrzFrmSrchQuery dto, Pageable pageable) throws Exception {
		return atrzFrmJpaRepository.srchAtrzFrm(dto, pageable);
	}

	/***
	 * 결재 양식 상세 조회
	 */
	@Override
	public AtrzFrmResponse findAtrzFrm(AtrzFrmFindQuery dto) throws Exception {
		return atrzFrmJpaRepository.findAtrzFrm(dto);
	}
}