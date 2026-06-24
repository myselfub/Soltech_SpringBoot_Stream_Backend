package kr.co.soltech.groupware.msg.infrastructure;

import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.application.repository.MsgQueryRepository;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.infrastructure.persistence.MsgJpaRepository;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메세지 Query 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class MsgQueryRepositoryImpl implements MsgQueryRepository {
	/***
	 * 메세지 JPA 통합 레파지토리 인터페이스
	 */
	private final MsgJpaRepository msgJpaRepository;

	/***
	 * 메세지 목록 조회
	 */
	@Override
	public Page<MsgResponse> srchMsg(MsgSrchQuery dto, Pageable pageable) throws Exception {
		return msgJpaRepository.srchMsg(dto, pageable);
	}

	/***
	 * 메세지 상세 조회
	 */
	@Override
	public MsgResponse findMsg(MsgFindQuery dto) throws Exception {
		return msgJpaRepository.findMsg(dto);
	}

	/***
	 * 메세지 언어와 메세지 분류로 메세지 목록 조회
	 */
	@Override
	public List<MsgEntity> findByIdMsgLangAndIdMsgClsfInAndUseYn(String msgLang, List<String> msgClsfList) throws Exception {
		return msgJpaRepository.findByIdMsgLangAndIdMsgClsfInAndUseYn(msgLang, msgClsfList, 'Y');
	}

	/***
	 * 그룹화된 메세지 언어 목록 조회
	 */
	@Override
	public Set<String> srchDistinctMsgLang() throws Exception {
		return msgJpaRepository.srchDistinctMsgLang();
	}
}