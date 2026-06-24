package kr.co.soltech.groupware.atdc.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atdc.application.AtdcMapper;
import kr.co.soltech.groupware.atdc.application.dto.AtdcDelCommand;
import kr.co.soltech.groupware.atdc.application.dto.AtdcUpsertCommand;
import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import kr.co.soltech.groupware.atdc.domain.repository.AtdcCommandRepository;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 근태 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AtdcCommandService {
	/***
	 * 근태 Command 레포지토리 인터페이스
	 */
	private final AtdcCommandRepository atdcCommandRepository;

	/***
	 * 근태 매퍼 클래스
	 */
	private final AtdcMapper atdcMapper;

	/***
	 * 근태 등록/수정
	 * 
	 * @param dto : 근태 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atdcCnt", "atdcInfoCnt" }, allEntries = true)
	public int upsertAtdc(AtdcUpsertCommand dto) throws Exception {
		AtdcEntity entity = atdcMapper.of(dto);
		entity.preCommand();
		entity.prePersist();

		int updatedRows = atdcCommandRepository.upsertAtdc(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 근태 등록/수정
	 * 
	 * @param dtoList : 근태 등록/수정 Command DTO 레코드 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atdcCnt", "atdcInfoCnt" }, allEntries = true)
	public int upsertAllAtdc(List<AtdcUpsertCommand> dtoList) throws Exception {
		List<AtdcEntity> entityList = dtoList.stream().map(dto -> {
			AtdcEntity entity = atdcMapper.of(dto);
			entity.preCommand();
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = atdcCommandRepository.upsertAllAtdc(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 근태 삭제
	 * 
	 * @param dto : 근태 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atdcCnt", "atdcInfoCnt" }, allEntries = true)
	public int delAtdc(AtdcDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtdcEntity entity = atdcMapper.of(dto);
		entity.preCommand();
		entity.preUpdate();
		entity.delete();

		int updatedRows = atdcCommandRepository.delAtdc(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}