package kr.co.soltech.groupware.schdl.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;
import kr.co.soltech.groupware.schdl.domain.repository.SchdlCommandRepository;
import kr.co.soltech.groupware.schdl.infrastructure.persistence.SchdlJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 일정 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class SchdlCommandRepositoryImpl implements SchdlCommandRepository {
	/***
	 * 일정 JPA 통합 레파지토리 인터페이스
	 */
	private final SchdlJpaRepository schdlJpaRepository;

	/***
	 * 일정 등록/수정
	 */
	@Override
	public int upsertSchdl(SchdlEntity entity) throws Exception {
		return schdlJpaRepository.upsertSchdl(entity);
	}

	/***
	 * 다중 일정 등록/수정
	 */
	public int upsertAllSchdl(List<SchdlEntity> entityList) throws Exception {
		return schdlJpaRepository.upsertAllSchdl(entityList);
	}

	/***
	 * 일정 삭제
	 */
	@Override
	public int delSchdl(SchdlEntity entity) throws Exception {
		return schdlJpaRepository.delSchdl(entity);
	}
}