package kr.co.soltech.groupware.cmmncd.application.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.cmmncd.application.CmmnCdMapper;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.repository.CmmnCdQueryRepository;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 어플리케이션 Query 서비스 클래스
 * <p>
 * Application (유스케이스 계층)
 * </p>
 * <ul>
 * <li>워크플로우(도메인 조합)</li>
 * <li>R(읽기) 트랜잭션 관련</li>
 * <li>외부 연동 등 담당</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CmmnCdQueryService {
	/***
	 * 공통코드 Query 레포지토리 인터페이스
	 */
	private final CmmnCdQueryRepository cmmnCdQueryRepository;

	/***
	 * 공통코드 매퍼 클래스
	 */
	private final CmmnCdMapper cmmnCdMapper;

	/***
	 * 공통코드 목록 조회
	 * 
	 * @param dto      공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public Page<CmmnCdResponse> srchCmmnCd(CmmnCdSrchQuery dto, Pageable pageable) throws Exception {
		Page<CmmnCdResponse> result = cmmnCdQueryRepository.srchCmmnCd(dto, pageable);
		result.stream().forEach(CmmnCdResponse::serialize);

		return result;
	}

	/***
	 * 공통코드 상세 조회
	 * 
	 * @param dto 공통코드 상세 조회 조건 ({@link CmmnCdFindQuery})
	 * @return 공통코드 상세 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public CmmnCdResponse findCmmnCd(CmmnCdFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		CmmnCdResponse result = cmmnCdQueryRepository.findCmmnCd(dto);
		result.serialize();

		return result;
	}

	/***
	 * 사용자용 공통코드 목록 조회
	 * 
	 * @param cmmnCdClsfUserDfnVl1 공통코드 분류 사용자정의 값1
	 * @return 사용자용 공통코드 목록 ({@link CmmnCdResponse})
	 * @throws Exception
	 */
	public List<CmmnCdResponse> srchUserCmmnCd(String cmmnCdClsfUserDfnVl1) throws Exception {
		return cmmnCdQueryRepository.srchUserCmmnCd(cmmnCdClsfUserDfnVl1);
	}

	/***
	 * 조직도용 공통코드(부서) 목록 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 조직도용 부서코드 목록
	 * @throws Exception
	 */
	public List<Map<String, Object>> srchOgnzChrtDept(CmmnCdSrchQuery dto) throws Exception {
		return cmmnCdQueryRepository.srchOgnzChrtDept(dto);
	}

	/***
	 * 도메인별 파일 업로드 확장자 허용 목록 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 도메인별 파일 업로드 확장자 허용 목록
	 * @throws Exception
	 */
	@Cacheable(value = "supportExtension", key = "#p0.cmmnCdId")
	public List<String> srchSupportExtn(CmmnCdSrchQuery dto) throws Exception {
		if (dto == null || dto.isInvalidCmmnCdId()) {
			throw CustomExceptionDTO.of("ERROR_0001", "cmmnCdId", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		CmmnCdResponse cmmnCdResponse = cmmnCdQueryRepository.srchSupportExtn(dto);
		String cmmnCdUserDfnVl = cmmnCdResponse.getCmmnCdUserDfnVl1() + "," + cmmnCdResponse.getCmmnCdUserDfnVl2() + ","
				+ cmmnCdResponse.getCmmnCdUserDfnVl3();
		List<String> extensionList = new ArrayList<String>();
		for (String extension : cmmnCdUserDfnVl.split(",")) {
			extensionList.add(extension);
		}

		return extensionList;
	}

	/***
	 * 결재, 근태, 휴가, 일정 구분코드 맵핑 조회
	 * 
	 * @param dto 공통코드 목록 조회 조건 ({@link CmmnCdSrchQuery})
	 * @return 결재, 근태, 휴가, 일정 구분코드 맵핑
	 * @throws Exception
	 */
	@Cacheable(value = "atrzMapping", key = "#p0.cmmnCdId + '-' + (#p0.cmmnCdUserDfnVl1 == null ? (#p0.cmmnCdUserDfnVl2 == null ? '' : #p0.cmmnCdUserDfnVl2) : #p0.cmmnCdUserDfnVl1)")
	public Map<String, Object> srchAtrzMapping(CmmnCdSrchQuery dto) throws Exception {
		return cmmnCdQueryRepository.srchAtrzMapping(dto);
	}
}