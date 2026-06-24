package kr.co.soltech.groupware.cmmncd.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.cmmncd.application.CmmnCdMapper;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdDelCommand;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdUpsertCommand;
import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;
import kr.co.soltech.groupware.cmmncd.domain.repository.CmmnCdCommandRepository;
import kr.co.soltech.groupware.cmmncd.domain.service.CmmnCdDomainService;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 어플리케이션 Command 서비스 클래스
 * <p>
 * Application (유스케이스 계층)
 * </p>
 * <ul>
 * <li>워크플로우(도메인 조합)</li>
 * <li>CUD(쓰기) 트랜잭션 관련</li>
 * <li>외부 연동 등 담당</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class CmmnCdCommandService {
	/***
	 * 공통코드 Command 레포지토리 인터페이스
	 */
	private final CmmnCdCommandRepository cmmnCdCommandRepository;

	/***
	 * 공통코드 도메인 서비스 클래스
	 */
	private final CmmnCdDomainService cmmnCdDomainService;

	/***
	 * 공통코드 매퍼 클래스
	 */
	private final CmmnCdMapper cmmnCdMapper;

	/***
	 * 공통코드 등록/수정
	 * 
	 * @param dto 공통코드 등록/수정 정보 ({@link CmmnCdUpsertCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "cmmnCdCnt", allEntries = true)
	public int upsertCmmnCd(CmmnCdUpsertCommand dto) throws Exception {
		CmmnCdEntity entity = cmmnCdMapper.of(dto);
		entity.prePersist();

		int updatedRows = cmmnCdCommandRepository.delCmmnCd(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 공통코드 등록/수정
	 * 
	 * @param dtoList 공통코드 등록/수정 정보 ({@link CmmnCdUpsertCommand}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "cmmnCdCnt", allEntries = true)
	public int upsertAllCmmnCd(List<CmmnCdUpsertCommand> dtoList) throws Exception {
		List<CmmnCdEntity> entityList = dtoList.stream().map(dto -> {
			CmmnCdEntity entity = cmmnCdMapper.of(dto);
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = cmmnCdCommandRepository.upsertAllCmmnCd(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 공통코드 삭제
	 * 
	 * @param dto 공통코드 삭제 정보 ({@link CmmnCdDelCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "cmmnCdCnt", allEntries = true)
	public int delCmmnCd(CmmnCdDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		CmmnCdEntity entity = cmmnCdMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = cmmnCdCommandRepository.delCmmnCd(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}