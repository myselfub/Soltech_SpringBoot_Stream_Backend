package kr.co.soltech.groupware.atrz.frm.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atrz.frm.application.AtrzFrmMapper;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmDelCommand;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmUpsertCommand;
import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;
import kr.co.soltech.groupware.atrz.frm.domain.repository.AtrzFrmCommandRepository;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 양식 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AtrzFrmCommandService {
	/***
	 * 결재 양식 Command 레포지토리 인터페이스
	 */
	private final AtrzFrmCommandRepository atrzFrmCommandRepository;

	/***
	 * 결재 양식 매퍼 클래스
	 */
	private final AtrzFrmMapper atrzFrmMapper;

	/***
	 * 결재 양식 등록/수정
	 * 
	 * @param dto : 결재 양식 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "atrzFrmCnt", allEntries = true)
	public int upsertAtrzFrm(AtrzFrmUpsertCommand dto) throws Exception {
		AtrzFrmEntity entity = atrzFrmMapper.of(dto);
		entity.prePersist();

		int updatedRows = atrzFrmCommandRepository.upsertAtrzFrm(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 결재 양식 삭제
	 * 
	 * @param dto : 결재 양식 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "atrzFrmCnt", allEntries = true)
	public int delAtrzFrm(AtrzFrmDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzFrmEntity entity = atrzFrmMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = atrzFrmCommandRepository.delAtrzFrm(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}