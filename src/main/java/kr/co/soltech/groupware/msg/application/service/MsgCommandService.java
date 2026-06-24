package kr.co.soltech.groupware.msg.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.service.CustomMsgProvider;
import kr.co.soltech.groupware.msg.application.MsgMapper;
import kr.co.soltech.groupware.msg.application.dto.MsgDelCommand;
import kr.co.soltech.groupware.msg.application.dto.MsgUpsertCommand;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.domain.repository.MsgCommandRepository;
import lombok.extern.slf4j.Slf4j;

/***
 * 메세지 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class MsgCommandService {
	/***
	 * 메세지 Command 레포지토리 인터페이스
	 */
	private final MsgCommandRepository msgCommandRepository;

	/***
	 * 메세지 매퍼 클래스
	 */
	private final MsgMapper msgMapper;

	/***
	 * 커스텀 메세지 프로바이더
	 */
	@Lazy
	private final CustomMsgProvider customMsgProvider;

	/***
	 * 생성자(Lazy로 인해 생성자 직접 작성)
	 * 
	 * @param msgCommandRepository : 메세지 Command 레포지토리 인터페이스
	 * @param msgMapper            : 메세지 매퍼 클래스
	 * @param customMsgProvider    : 커스텀 메세지 프로바이더(순환 의존성 문제로 @Lazy 로 지연)
	 */
	public MsgCommandService(MsgCommandRepository msgCommandRepository, MsgMapper msgMapper,
			@Lazy CustomMsgProvider customMsgProvider) {
		this.msgCommandRepository = msgCommandRepository;
		this.msgMapper = msgMapper;
		this.customMsgProvider = customMsgProvider;
	}

	/***
	 * 메세지 등록/수정
	 * 
	 * @param dto : 메세지 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "msgCnt", allEntries = true)
	public int upsertMsg(MsgUpsertCommand dto) throws Exception {
		MsgEntity entity = msgMapper.of(dto);
		entity.prePersist();

		int updatedRows = msgCommandRepository.upsertMsg(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}
		customMsgProvider.setIsUpdate(true);

		return updatedRows;
	}

	/***
	 * 다중 메세지 등록/수정
	 * 
	 * @param dtoList : 메세지 등록/수정 Command DTO 레코드 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "msgCnt", allEntries = true)
	public int upsertAllMsg(List<MsgUpsertCommand> dtoList) throws Exception {
		List<MsgEntity> entityList = dtoList.stream().map(dto -> {
			MsgEntity entity = msgMapper.of(dto);
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = msgCommandRepository.upsertAllMsg(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}
		customMsgProvider.setIsUpdate(true);

		return updatedRows;
	}

	/***
	 * 메세지 삭제
	 * 
	 * @param dto : 메세지 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "msgCnt", allEntries = true)
	public int delMsg(MsgDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		MsgEntity entity = msgMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = msgCommandRepository.delMsg(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}
		customMsgProvider.setIsUpdate(true);

		return updatedRows;
	}
}