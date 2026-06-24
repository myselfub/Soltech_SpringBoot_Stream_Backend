package kr.co.soltech.groupware.atrz.application.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atrz.application.AtrzMapper;
import kr.co.soltech.groupware.atrz.application.dto.AtrzDelCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzFindQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;
import kr.co.soltech.groupware.atrz.domain.repository.AtrzCommandRepository;
import kr.co.soltech.groupware.atrz.domain.service.AtrzDomainService;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class AtrzCommandService {
	/***
	 * 확장자명, 파일 관련 도메인명
	 */
	private final String domainNm = "atrz";

	/***
	 * 결재 Command 레포지토리 인터페이스
	 */
	private final AtrzCommandRepository atrzCommandRepository;

	/***
	 * 결재 어플리케이션 Query 서비스 클래스
	 */
	private final AtrzQueryService atrzQueryService;

	/***
	 * 결재 매퍼 클래스
	 */
	private final AtrzMapper atrzMapper;

	/***
	 * 결재 도메인 서비스 클래스
	 */
	private final AtrzDomainService atrzDomainService;

	/***
	 * 결재 등록/수정
	 * 
	 * @param dto : 결재 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atrzCnt", "atrzCmptnCnt", "atrzUnCmptnCnt" }, allEntries = true)
	public int upsertAtrz(AtrzUpsertCommand dto) throws Exception {
		if (dto.isCreate()) {
			String year = String.valueOf(LocalDateTime.now().getYear());
			dto = dto.toBuilder().docNo(atrzQueryService.findMaxDocNo(year)).build();
		}
		AtrzEntity entity = atrzMapper.of(dto);
		entity.preCommand();
		entity.prePersist();

		List<FileUpsertCommand> fileCommandDTOList = atrzDomainService.createFileCommandDTO(dto, domainNm);
		dto = atrzDomainService.setFileInfo(dto, fileCommandDTOList);
		dto = atrzDomainService.camelToSnake(dto);

		int updatedRows = atrzCommandRepository.upsertAtrz(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		atrzDomainService.upsertAtrzLinkFile(fileCommandDTOList);
		atrzDomainService.upsertAtrzLinkVctn(dto);

		return updatedRows;
	}

	/***
	 * 결재 삭제
	 * 
	 * @param dto : 결재 삭제 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atrzCnt", "atrzCmptnCnt", "atrzUnCmptnCnt" }, allEntries = true)
	public int delAtrz(AtrzDelCommand dto) throws Exception {
		if (dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzEntity entity = atrzMapper.of(dto);
		entity.preCommand();
		entity.prePersist();
		entity.delete();

		int updatedRows = atrzCommandRepository.delAtrz(entity);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		return updatedRows;
	}

	/***
	 * 결재 상태 수정
	 * 
	 * @param dto : 결재 등록/수정 Command DTO 레코드
	 * @return 업데이트 로우 수
	 * @throws Exception
	 */
	@CacheEvict(value = { "atrzCnt", "atrzCmptnCnt", "atrzUnCmptnCnt" }, allEntries = true)
	public int updtAtrzStts(AtrzUpdtSttsCommand dto) throws Exception {
		if (dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		// TODO: 결재자인지 협조자인지 참조자인지 판별 로직 추가
		String updateKey = "atrz_info%";
		if (ObjectUtils.isEmpty(updateKey) || (!updateKey.startsWith("atrz_info") && !updateKey.startsWith("cprt_info")
				&& !updateKey.startsWith("rfrnc_info"))) {
			updateKey = "atrz_info%";
		} else if (!updateKey.endsWith("%")) {
			updateKey += "%";
		}

		int updatedRows = atrzCommandRepository.updtAtrzStts(dto, updateKey);
		if (updatedRows == 0) {
			throw CustomExceptionDTO.of("ERROR_0000", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("No matching results."));
		}

		AtrzFindQuery queryDTO = AtrzFindQuery.builder().docNo(dto.docNo()).build();
		AtrzResponse updatedAtrzResponse = atrzQueryService.findAtrz(queryDTO);
		atrzDomainService.updtAtrzSttsLinkAtdc(updatedAtrzResponse);
		atrzDomainService.updtAtrzSttsLinkSchdl(updatedAtrzResponse);

		return updatedRows;
	}
}