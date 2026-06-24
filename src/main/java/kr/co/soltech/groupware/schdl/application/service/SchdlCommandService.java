package kr.co.soltech.groupware.schdl.application.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.schdl.application.SchdlMapper;
import kr.co.soltech.groupware.schdl.application.dto.SchdlDelCommand;
import kr.co.soltech.groupware.schdl.application.dto.SchdlUpsertCommand;
import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;
import kr.co.soltech.groupware.schdl.domain.repository.SchdlCommandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 일정 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class SchdlCommandService {
	/***
	 * 일정 Command 레포지토리 인터페이스
	 */
	private final SchdlCommandRepository schdlCommandRepository;

	/***
	 * 일정 매퍼 클래스
	 */
	private final SchdlMapper schdlMapper;

	/***
	 * 일정 등록/수정
	 * 
	 * @param dto 일정 등록/수정 정보 ({@link SchdlUpsertCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "schdlCnt", allEntries = true)
	public int upsertSchdl(SchdlUpsertCommand dto) throws Exception {
		dto = dto.prepareId();

		SchdlEntity entity = schdlMapper.of(dto);
		entity.prePersist();

		int updatedRows = schdlCommandRepository.upsertSchdl(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 일정 등록/수정
	 * 
	 * @param dtoList 일정 등록/수정 정보 ({@link SchdlUpsertCommand}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "schdlCnt", allEntries = true)
	public int upsertAllSchdl(List<SchdlUpsertCommand> dtoList) throws Exception {
		List<SchdlEntity> entityList = new ArrayList<SchdlEntity>();
		for (SchdlUpsertCommand dto : dtoList) {
			dto = dto.prepareId();
			SchdlEntity entity = schdlMapper.of(dto);
			entity.prePersist();

			entityList.add(entity);
		}

		int updatedRows = schdlCommandRepository.upsertAllSchdl(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 일정 삭제
	 * 
	 * @param dto 일정 삭제 정보 ({@link SchdlDeleteCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "schdlCnt", allEntries = true)
	public int delSchdl(SchdlDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		try {
			SoltechUtils.base62Decode(dto.schdlId());
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "schdlId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		SchdlEntity entity = schdlMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = schdlCommandRepository.delSchdl(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}