package kr.co.soltech.groupware.msg.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;

/***
 * 메세지 커스텀 JPA Query 레파지토리 인터페이스
 */
interface CustomMsgJpaQueryRepository {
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
}