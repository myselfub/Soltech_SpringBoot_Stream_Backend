package kr.co.soltech.groupware.msg.application.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;

/***
 * 메세지 Query 레포지토리 인터페이스
 */
public interface MsgQueryRepository {
	/***
	 * 메세지 목록 조회
	 * 
	 * @param dto      : 메세지 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 메세지 목록
	 * @throws Exception
	 */
	public Page<MsgResponse> srchMsg(MsgSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 메세지 상세 조회
	 * 
	 * @param dto : 메세지 상세 조회 Query DTO 레코드
	 * @return 메세지 상세
	 * @throws Exception
	 */
	public MsgResponse findMsg(MsgFindQuery dto) throws Exception;

	/***
	 * 메세지 언어와 메세지 분류로 메세지 목록 조회
	 * 
	 * @param msgLang     : 메세지 언어
	 * @param msgClsfList : 메세지 분류 목록
	 * @return 메세지 목록
	 * @throws Exception
	 */
	public List<MsgEntity> findByIdMsgLangAndIdMsgClsfInAndUseYn(String msgLang, List<String> msgClsfList) throws Exception;

	/***
	 * 그룹화된 메세지 언어 목록 조회
	 * 
	 * @return 메세지 언어 목록
	 * @throws Exception
	 */
	public Set<String> srchDistinctMsgLang() throws Exception;
}