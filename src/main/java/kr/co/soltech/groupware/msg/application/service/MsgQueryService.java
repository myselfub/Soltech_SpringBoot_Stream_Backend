package kr.co.soltech.groupware.msg.application.service;

import java.util.List;
import java.util.Set;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.msg.application.MsgMapper;
import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.application.repository.MsgQueryRepository;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메세지 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MsgQueryService {
	/***
	 * 메세지 Query 레포지토리 인터페이스
	 */
	private final MsgQueryRepository msgQueryRepository;

	/***
	 * 메세지 매퍼 클래스
	 */
	private final MsgMapper msgMapper;

	/***
	 * 메세지 목록 조회
	 * 
	 * @param dto      : 메세지 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 메세지 목록
	 * @throws Exception
	 */
	public Page<MsgResponse> srchMsg(MsgSrchQuery dto, Pageable pageable) throws Exception {
		Page<MsgResponse> result = msgQueryRepository.srchMsg(dto, pageable);
		result.stream().forEach(MsgResponse::serialize);

		return result;
	}

	/***
	 * 메세지 상세 조회
	 * 
	 * @param dto : 메세지 상세 조회 Query DTO 레코드
	 * @return 메세지 상세
	 * @throws Exception
	 */
	public MsgResponse findMsg(MsgFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		MsgResponse result = msgQueryRepository.findMsg(dto);
		result.serialize();

		return result;
	}

	/***
	 * 메세지 언어와 메세지 분류로 메세지 목록 조회
	 */
	public List<MsgResponse> srchByMsgLangAndMsgClsfIn(String msgLang, List<String> msgClsfList) throws Exception {
		List<MsgEntity> entityList = msgQueryRepository.findByIdMsgLangAndIdMsgClsfInAndUseYn(msgLang, msgClsfList);
		List<MsgResponse> result = entityList.stream().map(entity -> msgMapper.to(entity)).toList();

		return result;
	}

	/***
	 * 그룹화된 메세지 언어 목록 조회
	 */
	public Set<String> srchDistinctMsgLang() throws Exception {
		return msgQueryRepository.srchDistinctMsgLang();
	}
}