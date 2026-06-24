package kr.co.soltech.groupware.cmmncdclsf.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;
import kr.co.soltech.groupware.cmmncdclsf.domain.repository.CmmnCdClsfCommandRepository;
import kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence.CmmnCdClsfJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 분류 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class CmmnCdClsfCommandRepositoryImpl implements CmmnCdClsfCommandRepository {
	/***
	 * 공통코드 분류 JPA 통합 레파지토리 인터페이스
	 */
	private final CmmnCdClsfJpaRepository cmmnCdClsfJpaRepository;

	/***
	 * 공통코드 분류 등록/수정
	 */
	@Override
	public int upsertCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception {
		return cmmnCdClsfJpaRepository.upsertCmmnCdClsf(entity);
	}

	/***
	 * 공통코드 분류 삭제
	 */
	@Override
	public int delCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception {
		return cmmnCdClsfJpaRepository.delCmmnCdClsf(entity);
	}
}