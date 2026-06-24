package kr.co.soltech.groupware.menu.application.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.menu.application.MenuMapper;
import kr.co.soltech.groupware.menu.application.dto.MenuDelCommand;
import kr.co.soltech.groupware.menu.application.dto.MenuUpsertCommand;
import kr.co.soltech.groupware.menu.domain.model.MenuEntity;
import kr.co.soltech.groupware.menu.domain.repository.MenuCommandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메뉴 어플리케이션 Command 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class MenuCommandService {
	/***
	 * 메뉴 Command 레포지토리 인터페이스
	 */
	private final MenuCommandRepository menuCommandRepository;

	/***
	 * 메뉴 매퍼 클래스
	 */
	private final MenuMapper menuMapper;

	/***
	 * 메뉴 등록/수정
	 * 
	 * @param dto : 메뉴 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "menuCnt", allEntries = true)
	public int upsertMenu(MenuUpsertCommand dto) throws Exception {
		MenuEntity entity = menuMapper.of(dto);
		entity.preCommand();
		entity.prePersist();

		int updatedRows = menuCommandRepository.upsertMenu(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 다중 메뉴 등록/수정
	 * 
	 * @param dtoList : 메뉴 등록/수정 Command DTO 레코드 목록
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "menuCnt", allEntries = true)
	public int upsertAllMenu(List<MenuUpsertCommand> dtoList) throws Exception {
		List<MenuEntity> entityList = dtoList.stream().map(dto -> {
			MenuEntity entity = menuMapper.of(dto);
			entity.preCommand();
			entity.prePersist();

			return entity;
		}).toList();

		int updatedRows = menuCommandRepository.upsertAllMenu(entityList);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 메뉴 삭제
	 * 
	 * @param dto : 메뉴 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = "menuCnt", allEntries = true)
	public int delMenu(MenuDelCommand dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		MenuEntity entity = menuMapper.of(dto);
		entity.preCommand();
		entity.preUpdate();
		entity.delete();

		int updatedRows = menuCommandRepository.delMenu(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}
}