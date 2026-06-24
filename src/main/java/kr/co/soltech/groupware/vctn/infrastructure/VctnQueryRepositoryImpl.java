package kr.co.soltech.groupware.vctn.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.application.repository.VctnQueryRepository;
import kr.co.soltech.groupware.vctn.infrastructure.persistence.VctnJpaRepository;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴가 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class VctnQueryRepositoryImpl implements VctnQueryRepository {
	/***
	 * 휴가 JPA 통합 레파지토리 인터페이스
	 */
	private final VctnJpaRepository vctnJpaRepository;

	/***
	 * 휴가 목록 조회
	 */
	@Override
	public Page<VctnResponse> srchVctn(VctnSrchQuery dto, Pageable pageable) throws Exception {
		return vctnJpaRepository.srchVctn(dto, pageable);
	}

	/***
	 * 휴가 상세 조회
	 */
	@Override
	public VctnResponse findVctn(VctnFindQuery dto) throws Exception {
		return vctnJpaRepository.findVctn(dto);
	}

	/***
	 * 휴가 정보 목록 조회
	 */
	@Override
	public Page<VctnResponse> srchVctnInfo(VctnSrchQuery dto, Pageable pageable) throws Exception {
		return vctnJpaRepository.srchVctnInfo(dto, pageable);
	}
}