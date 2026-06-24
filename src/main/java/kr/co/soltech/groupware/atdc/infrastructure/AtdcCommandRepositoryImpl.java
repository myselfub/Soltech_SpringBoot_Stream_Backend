package kr.co.soltech.groupware.atdc.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import kr.co.soltech.groupware.atdc.domain.repository.AtdcCommandRepository;
import kr.co.soltech.groupware.atdc.infrastructure.persistence.AtdcJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 근태 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class AtdcCommandRepositoryImpl implements AtdcCommandRepository {
	/***
	 * 근태 JPA 통합 레파지토리 인터페이스
	 */
	private final AtdcJpaRepository atdcJpaRepository;
	// private final int FETCH_LIMIT = DatasConfig.getStreamingPagePerSize();

	/***
	 * 근태 등록/수정
	 */
	@Override
	public int upsertAtdc(AtdcEntity entity) throws Exception {
		return atdcJpaRepository.upsertAtdc(entity);
	}

	/***
	 * 다중 근태 등록/수정
	 */
	@Override
	public int upsertAllAtdc(List<AtdcEntity> entityList) throws Exception {
		return atdcJpaRepository.upsertAllAtdc(entityList);
	}

	/***
	 * 근태 삭제
	 */
	@Override
	public int delAtdc(AtdcEntity entity) throws Exception {
		return atdcJpaRepository.delAtdc(entity);
	}
}