package kr.co.soltech.groupware.msg.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.domain.repository.MsgCommandRepository;
import kr.co.soltech.groupware.msg.infrastructure.persistence.MsgJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메세지 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class MsgCommandRepositoryImpl implements MsgCommandRepository {
	/***
	 * 메세지 JPA 통합 레파지토리 인터페이스
	 */
	private final MsgJpaRepository msgJpaRepository;

	/***
	 * 메세지 등록/수정
	 */
	@Override
	public int upsertMsg(MsgEntity entity) throws Exception {
		return msgJpaRepository.upsertMsg(entity);
	}

	/***
	 * 다중 메세지 등록/수정
	 */
	public int upsertAllMsg(List<MsgEntity> entityList) throws Exception {
		return msgJpaRepository.upsertAllMsg(entityList);
	}

	/***
	 * 메세지 삭제
	 */
	@Override
	public int delMsg(MsgEntity entity) throws Exception {
		return msgJpaRepository.delMsg(entity);
	}
}