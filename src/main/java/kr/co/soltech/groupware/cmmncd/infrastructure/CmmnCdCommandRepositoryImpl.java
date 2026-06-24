package kr.co.soltech.groupware.cmmncd.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;
import kr.co.soltech.groupware.cmmncd.domain.repository.CmmnCdCommandRepository;
import kr.co.soltech.groupware.cmmncd.infrastructure.persistence.CmmnCdJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 Command 레포지토리 인터페이스
 * <p>
 * Command(CUD) 저장소 호출용
 * </p>
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class CmmnCdCommandRepositoryImpl implements CmmnCdCommandRepository {
	/***
	 * 공통코드 JPA 통합 레파지토리 인터페이스
	 */
	private final CmmnCdJpaRepository cmmnCdJpaRepository;

	/***
	 * 공통코드 등록/수정
	 */
	@Override
	public int upsertCmmnCd(CmmnCdEntity entity) throws Exception {
		return cmmnCdJpaRepository.upsertCmmnCd(entity);
	}

	/***
	 * 다중 공통코드 등록/수정
	 */
	public int upsertAllCmmnCd(List<CmmnCdEntity> entityList) throws Exception {
		return cmmnCdJpaRepository.upsertAllCmmnCd(entityList);
	}

	/***
	 * 공통코드 삭제
	 */
	@Override
	public int delCmmnCd(CmmnCdEntity entity) throws Exception {
		return cmmnCdJpaRepository.delCmmnCd(entity);
	}
}