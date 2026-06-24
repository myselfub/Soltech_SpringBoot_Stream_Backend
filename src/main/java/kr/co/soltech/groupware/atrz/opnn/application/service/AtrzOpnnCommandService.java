package kr.co.soltech.groupware.atrz.opnn.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atrz.opnn.application.AtrzOpnnMapper;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnDelCommand;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnUpsertCommand;
import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;
import kr.co.soltech.groupware.atrz.opnn.domain.repository.AtrzOpnnCommandRepository;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 의견 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AtrzOpnnCommandService {
	/***
	 * 결재 의견 Command 레포지토리 인터페이스
	 */
	private final AtrzOpnnCommandRepository atrzOpnnCommandRepository;

	/***
	 * 결재 의견 매퍼 클래스
	 */
	private final AtrzOpnnMapper atrzOpnnMapper;

	/***
	 * 결재 의견 등록/수정
	 * 
	 * @param dto : 결재 의견 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "atrzOpnnCnt", allEntries = true)
	public int upsertAtrzOpnn(AtrzOpnnUpsertCommand dto) throws Exception {
		dto = dto.prepareId();
		AtrzOpnnEntity entity = atrzOpnnMapper.of(dto);
		entity.prePersist();

		int updatedRows = atrzOpnnCommandRepository.upsertAtrzOpnn(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 결재 의견 삭제
	 * 
	 * @param dto : 결재 의견 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "atrzOpnnCnt", allEntries = true)
	public int delAtrzOpnn(AtrzOpnnDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalidOpnnId()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		if (dto == null || dto.isInvalidRgtrId()) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		try {
			SoltechUtils.base62Decode(dto.opnnId());
		} catch (Exception e) {
			throw CustomExceptionDTO.of("ERROR_0001", "opnnId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzOpnnEntity entity = atrzOpnnMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = atrzOpnnCommandRepository.delAtrzOpnn(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}