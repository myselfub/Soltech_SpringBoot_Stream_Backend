package kr.co.soltech.groupware.cmmncdclsf.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.repository.CmmnCdClsfQueryRepository;
import kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence.CmmnCdClsfJpaRepository;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 분류 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class CmmnCdClsfQueryRepositoryImpl implements CmmnCdClsfQueryRepository {
	/***
	 * 공통코드 분류 JPA 통합 레파지토리 인터페이스
	 */
	private final CmmnCdClsfJpaRepository cmmnCdClsfJpaRepository;

	/***
	 * 공통코드 분류 목록 조회
	 */
	@Override
	public Page<CmmnCdClsfResponse> srchCmmnCdClsf(CmmnCdClsfSrchQuery dto, Pageable pageable) throws Exception {
		return cmmnCdClsfJpaRepository.srchCmmnCdClsf(dto, pageable);
	}

	/***
	 * 공통코드 분류 상세 조회
	 */
	@Override
	public CmmnCdClsfResponse findCmmnCdClsf(CmmnCdClsfFindQuery dto) throws Exception {
		return cmmnCdClsfJpaRepository.findCmmnCdClsf(dto);
	}
}