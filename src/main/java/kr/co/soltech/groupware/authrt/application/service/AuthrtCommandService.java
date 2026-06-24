package kr.co.soltech.groupware.authrt.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.authrt.application.AuthrtMapper;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtDelCommand;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtUpsertCommand;
import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;
import kr.co.soltech.groupware.authrt.domain.repository.AuthrtCommandRepository;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 권한 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AuthrtCommandService {
	/***
	 * 권한 Command 레포지토리 인터페이스
	 */
	private final AuthrtCommandRepository authrtCommandRepository;

	/***
	 * 권한 매퍼 클래스
	 */
	private final AuthrtMapper authrtMapper;

	/***
	 * 권한 등록/수정
	 * 
	 * @param dto : 권한 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "authrtCnt", "userAuth" }, allEntries = true)
	public int upsertAuthrt(AuthrtUpsertCommand dto) throws Exception {
		AuthrtEntity entity = authrtMapper.of(dto);
		entity.preCommand();
		entity.prePersist();

		int updatedRows = authrtCommandRepository.upsertAuthrt(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 권한 삭제
	 * 
	 * @param dto : 권한 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "authrtCnt", "userAuth" }, allEntries = true)
	public int delAuthrt(AuthrtDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AuthrtEntity entity = authrtMapper.of(dto);
		entity.preCommand();
		entity.preUpdate();
		entity.delete();

		int updatedRows = authrtCommandRepository.delAuthrt(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}