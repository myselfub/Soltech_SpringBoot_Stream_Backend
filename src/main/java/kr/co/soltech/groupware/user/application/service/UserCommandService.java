package kr.co.soltech.groupware.user.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.user.application.UserMapper;
import kr.co.soltech.groupware.user.application.dto.UserDelCommand;
import kr.co.soltech.groupware.user.application.dto.UserUpsertCommand;
import kr.co.soltech.groupware.user.domain.model.UserEntity;
import kr.co.soltech.groupware.user.domain.repository.UserCommandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 사용자 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class UserCommandService {
	/***
	 * 사용자 Command 레포지토리 인터페이스
	 */
	private final UserCommandRepository userCommandRepository;

	/***
	 * 사용자 매퍼 클래스
	 */
	private final UserMapper userMapper;

	/***
	 * 사용자 등록/수정
	 * 
	 * @param dto 사용자 등록/수정 정보 ({@link UserUpsertCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "userCnt", allEntries = true)
	public int upsertUser(UserUpsertCommand dto) throws Exception {
		UserEntity entity = userMapper.of(dto);
		entity.preCommand();
		entity.prePersist();

		int updatedRows = userCommandRepository.upsertUser(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 사용자 등록/수정
	 * 
	 * @param dtoList 사용자 등록/수정 정보 ({@link UserUpsertCommand}) 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "userCnt", allEntries = true)
	public int upsertAllUser(List<UserUpsertCommand> dtoList) throws Exception {
		List<UserEntity> entityList = dtoList.stream().map(dto -> {
			UserEntity entity = userMapper.of(dto);
			entity.preCommand();
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = userCommandRepository.upsertAllUser(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 사용자 삭제
	 * 
	 * @param dto 사용자 삭제 정보 ({@link UserDeleteCommand})
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "userCnt", allEntries = true)
	public int delUser(UserDelCommand dto) throws Exception {
		UserEntity entity = userMapper.of(dto);
		entity.preUpdate();
		entity.delete();

		int updatedRows = userCommandRepository.delUser(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}