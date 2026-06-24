package kr.co.soltech.groupware.hldy.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.hldy.application.HldyMapper;
import kr.co.soltech.groupware.hldy.application.dto.HldyDelCommand;
import kr.co.soltech.groupware.hldy.application.dto.HldyUpsertCommand;
import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;
import kr.co.soltech.groupware.hldy.domain.repository.HldyCommandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴일 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class HldyCommandService {
	/***
	 * 휴일 Command 레포지토리 인터페이스
	 */
	private final HldyCommandRepository hldyCommandRepository;

	/***
	 * 휴일 매퍼 클래스
	 */
	private final HldyMapper hldyMapper;

	/***
	 * 휴일 등록/수정
	 * 
	 * @param dto : 휴일 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "srchHldy", "hldyCnt" }, allEntries = true)
	public int upsertHldy(HldyUpsertCommand dto) throws Exception {
		HldyEntity entity = hldyMapper.of(dto);
		entity.prePersist();

		int updatedRows = hldyCommandRepository.upsertHldy(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 휴일 등록/수정
	 * 
	 * @param dtoList : 휴일 등록/수정 Command DTO 레코드 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "srchHldy", "hldyCnt" }, allEntries = true)
	public int upsertAllHldy(List<HldyUpsertCommand> dtoList) throws Exception {
		List<HldyEntity> entityList = dtoList.stream().map(dto -> {
			HldyEntity entity = hldyMapper.of(dto);
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = hldyCommandRepository.upsertAllHldy(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 휴일 삭제
	 * 
	 * @param dto : 휴일 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "srchHldy", "hldyCnt" }, allEntries = true)
	public int delHldy(HldyDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		HldyEntity entity = hldyMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = hldyCommandRepository.delHldy(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}