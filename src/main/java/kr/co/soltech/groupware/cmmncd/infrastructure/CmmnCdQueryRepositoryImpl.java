package kr.co.soltech.groupware.cmmncd.infrastructure;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdFindQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.repository.CmmnCdQueryRepository;
import kr.co.soltech.groupware.cmmncd.infrastructure.persistence.CmmnCdJpaRepository;
import kr.co.soltech.groupware.cmmncd.presentation.dto.CmmnCdResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 공통코드 Query 레포지토리 인터페이스
 * <p>
 * Query(R) 저장소 호출용
 * </p>
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class CmmnCdQueryRepositoryImpl implements CmmnCdQueryRepository {
	/***
	 * 공통코드 JPA 통합 레파지토리 인터페이스
	 */
	private final CmmnCdJpaRepository cmmnCdJpaRepository;

	/***
	 * 공통코드 목록 조회
	 */
	@Override
	public Page<CmmnCdResponse> srchCmmnCd(CmmnCdSrchQuery dto, Pageable pageable) throws Exception {
		return cmmnCdJpaRepository.srchCmmnCd(dto, pageable);
	}

	/***
	 * 공통코드 상세 조회
	 */
	@Override
	public CmmnCdResponse findCmmnCd(CmmnCdFindQuery dto) throws Exception {
		return cmmnCdJpaRepository.findCmmnCd(dto);
	}

	/***
	 * 사용자용 공통코드 목록 조회
	 */
	@Override
	public List<CmmnCdResponse> srchUserCmmnCd(String cmmnCdClsfUserDfnVl1) throws Exception {
		return cmmnCdJpaRepository.srchUserCmmnCd(cmmnCdClsfUserDfnVl1);
	}

	/***
	 * 조직도용 공통코드(부서) 목록 조회
	 */
	@Override
	public List<Map<String, Object>> srchOgnzChrtDept(CmmnCdSrchQuery dto) throws Exception {
		return cmmnCdJpaRepository.srchOgnzChrtDept(dto);
	}

	/***
	 * 도메인별 파일 업로드 확장자 허용 상세 조회
	 */
	@Override
	public CmmnCdResponse srchSupportExtn(CmmnCdSrchQuery dto) throws Exception {
		return cmmnCdJpaRepository.srchSupportExtn(dto);
	}

	/***
	 * 결재, 근태, 휴가, 일정 구분코드 맵핑 목록 조회
	 */
	@Override
	public Map<String, Object> srchAtrzMapping(CmmnCdSrchQuery dto) throws Exception {
		return cmmnCdJpaRepository.srchAtrzMapping(dto);
	}
}