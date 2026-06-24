package kr.co.soltech.groupware.vctn.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.vctn.application.VctnMapper;
import kr.co.soltech.groupware.vctn.application.dto.VctnDelCommand;
import kr.co.soltech.groupware.vctn.application.dto.VctnUpsertCommand;
import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import kr.co.soltech.groupware.vctn.domain.repository.VctnCommandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴가 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class VctnCommandService {
	/***
	 * 휴가 Command 레포지토리 인터페이스
	 */
	private final VctnCommandRepository vctnCommandRepository;

	/***
	 * 휴가 매퍼 클래스
	 */
	private final VctnMapper vctnMapper;

	/***
	 * 휴가 등록/수정
	 * 
	 * @param dto 휴가 등록/수정 정보 ({@link VctnUpsertCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "vctnCnt", "vctnInfoCnt" }, allEntries = true)
	public int upsertVctn(VctnUpsertCommand dto) throws Exception {
		VctnEntity entity = vctnMapper.of(dto);
		entity.prePersist();

		int updatedRows = vctnCommandRepository.upsertVctn(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 휴가 등록/수정
	 * 
	 * @param dtoList 휴가 등록/수정 정보 ({@link VctnUpsertCommand}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "vctnCnt", "vctnInfoCnt" }, allEntries = true)
	public int upsertAllVctn(List<VctnUpsertCommand> dtoList) throws Exception {
		List<VctnEntity> entityList = dtoList.stream().map(dto -> {
			VctnEntity entity = vctnMapper.of(dto);
			entity.preCommand();
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = vctnCommandRepository.upsertAllVctn(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 휴가 삭제
	 * 
	 * @param dto 휴가 삭제 정보 ({@link VctnDeleteCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "vctnCnt", "vctnInfoCnt" }, allEntries = true)
	public int delVctn(VctnDelCommand dto) throws Exception {
		VctnEntity entity = vctnMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = vctnCommandRepository.delVctn(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}