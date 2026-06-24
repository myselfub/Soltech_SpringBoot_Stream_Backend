package kr.co.soltech.groupware.hldy.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;
import kr.co.soltech.groupware.hldy.domain.repository.HldyCommandRepository;
import kr.co.soltech.groupware.hldy.infrastructure.persistence.HldyJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴일 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class HldyCommandRepositoryImpl implements HldyCommandRepository {
	/***
	 * 휴일 JPA 통합 레파지토리 인터페이스
	 */
	private final HldyJpaRepository hldyJpaRepository;

	/***
	 * 휴일 등록/수정
	 */
	@Override
	public int upsertHldy(HldyEntity entity) throws Exception {
		return hldyJpaRepository.upsertHldy(entity);
	}

	/***
	 * 다중 휴일 등록/수정
	 */
	public int upsertAllHldy(List<HldyEntity> entityList) throws Exception {
		return hldyJpaRepository.upsertAllHldy(entityList);
	}

	/***
	 * 휴일 삭제
	 */
	@Override
	public int delHldy(HldyEntity entity) throws Exception {
		return hldyJpaRepository.delHldy(entity);
	}
}