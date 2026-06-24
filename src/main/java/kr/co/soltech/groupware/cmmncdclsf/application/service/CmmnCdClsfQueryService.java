package kr.co.soltech.groupware.cmmncdclsf.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfFindQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.repository.CmmnCdClsfQueryRepository;
import kr.co.soltech.groupware.cmmncdclsf.presentation.dto.CmmnCdClsfResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 분류 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CmmnCdClsfQueryService {
	/***
	 * 공통코드 분류 Query 레포지토리 인터페이스
	 */
	private final CmmnCdClsfQueryRepository cmmnCdClsfQueryRepository;

	/***
	 * 공통코드 분류 목록 조회
	 * 
	 * @param dto      : 공통코드 분류 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 공통코드 분류 목록
	 * @throws Exception
	 */
	public Page<CmmnCdClsfResponse> srchCmmnCdClsf(CmmnCdClsfSrchQuery dto, Pageable pageable) throws Exception {
		Page<CmmnCdClsfResponse> result = cmmnCdClsfQueryRepository.srchCmmnCdClsf(dto, pageable);
		result.stream().forEach(CmmnCdClsfResponse::serialize);

		return result;
	}

	/***
	 * 공통코드 분류 상세 조회
	 * 
	 * @param dto : 공통코드 분류 상세 조회 Query DTO 레코드
	 * @return 공통코드 분류 상세
	 * @throws Exception
	 */
	public CmmnCdClsfResponse findCmmnCdClsf(CmmnCdClsfFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		CmmnCdClsfResponse result = cmmnCdClsfQueryRepository.findCmmnCdClsf(dto);
		result.serialize();

		return result;
	}
}