package kr.co.soltech.groupware.cmmncdclsf.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.cmmncdclsf.application.CmmnCdClsfMapper;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfDelCommand;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfUpsertCommand;
import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;
import kr.co.soltech.groupware.cmmncdclsf.domain.repository.CmmnCdClsfCommandRepository;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 분류 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class CmmnCdClsfCommandService {
	/***
	 * 공통코드 분류 Command 레포지토리 인터페이스
	 */
	private final CmmnCdClsfCommandRepository cmmnCdClsfCommandRepository;

	/***
	 * 공통코드 분류 매퍼 클래스
	 */
	private final CmmnCdClsfMapper cmmnCdClsfMapper;

	/***
	 * 공통코드 분류 등록/수정
	 * 
	 * @param dto : 공통코드 분류 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "cmmnCdClsfCnt", allEntries = true)
	public int upsertCmmnCdClsf(CmmnCdClsfUpsertCommand dto) throws Exception {
		CmmnCdClsfEntity entity = cmmnCdClsfMapper.of(dto);
		entity.prePersist();

		int updatedRows = cmmnCdClsfCommandRepository.upsertCmmnCdClsf(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 공통코드 분류 삭제
	 * 
	 * @param dto : 공통코드 분류 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "cmmnCdClsfCnt", allEntries = true)
	public int delCmmnCdClsf(CmmnCdClsfDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		CmmnCdClsfEntity entity = cmmnCdClsfMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = cmmnCdClsfCommandRepository.delCmmnCdClsf(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}