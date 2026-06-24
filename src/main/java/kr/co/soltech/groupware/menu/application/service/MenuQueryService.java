package kr.co.soltech.groupware.menu.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.application.repository.MenuQueryRepository;
import kr.co.soltech.groupware.menu.presentation.dto.MenuResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 메뉴 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuQueryService {
	/***
	 * 메뉴 Query 레포지토리 인터페이스
	 */
	private final MenuQueryRepository menuQueryRepository;

	/***
	 * 메뉴 목록 조회
	 * 
	 * @param dto      : 메뉴 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 메뉴 목록
	 * @throws Exception
	 */
	public Page<MenuResponse> srchMenu(MenuSrchQuery dto, Pageable pageable) throws Exception {
		Page<MenuResponse> result = menuQueryRepository.srchMenu(dto, pageable);
		result.stream().forEach(MenuResponse::serialize);

		return result;
	}

	/***
	 * 메뉴 상세 조회
	 * 
	 * @param dto : 메뉴 상세 조회 Query DTO 레코드
	 * @return 메뉴 상세
	 * @throws Exception
	 */
	public MenuResponse findMenu(MenuFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		MenuResponse result = menuQueryRepository.findMenu(dto);
		result.serialize();

		return result;
	}
}