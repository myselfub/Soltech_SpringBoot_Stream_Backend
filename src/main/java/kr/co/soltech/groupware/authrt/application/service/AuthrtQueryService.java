package kr.co.soltech.groupware.authrt.application.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.authrt.application.AuthrtMapper;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.application.repository.AuthrtQueryRepository;
import kr.co.soltech.groupware.authrt.presentation.dto.AuthrtResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 권한 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthrtQueryService {
	/***
	 * 권한 Query 레포지토리 인터페이스
	 */
	private final AuthrtQueryRepository authrtQueryRepository;

	/***
	 * 권한 매퍼 클래스
	 */
	private final AuthrtMapper authrtMapper;

	/***
	 * 권한 목록 조회
	 * 
	 * @param dto      : 권한 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 권한 목록
	 * @throws Exception
	 */
	public Page<AuthrtResponse> srchAuthrt(AuthrtSrchQuery dto, Pageable pageable) throws Exception {
		Page<AuthrtResponse> result = authrtQueryRepository.srchAuthrt(dto, pageable);
		result.stream().forEach(AuthrtResponse::serialize);

		return result;
	}

	/***
	 * 권한 상세 조회
	 * 
	 * @param dto : 권한 상세 조회 Query DTO 레코드
	 * @return 권한 상세
	 * @throws Exception
	 */
	public AuthrtResponse findAuthrt(AuthrtFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AuthrtResponse result = authrtQueryRepository.findAuthrt(dto);
		result.serialize();

		return result;
	}

	/***
	 * 권한별 메뉴 목록 조회
	 * 
	 * @return 권한별 메뉴 목록
	 * @throws Exception
	 */
	@SuppressWarnings("rawtypes")
	public Map<String, List<String>> srchUrlAuth() throws Exception {
		List<Map<String, Object>> urlAuthList = authrtQueryRepository.srchUrlAuth();
		Map<String, List<String>> resultMap = new HashMap<String, List<String>>();
		for (Map urlAuth : urlAuthList) {
			String authrtSeCd = (String) urlAuth.get("authrt_se_cd");
			if (ObjectUtils.isEmpty(resultMap.get(authrtSeCd))) {
				resultMap.put(authrtSeCd, new ArrayList<String>());
			}
			resultMap.get(authrtSeCd).add((String) urlAuth.get("menu_url"));
		}

		return resultMap;
	}

	/***
	 * 사용자 권한 조회
	 * 
	 * @param userId     : 사용자 ID
	 * @param menuUrl    : 메뉴 URL
	 * @param menuMethod : 메뉴 메소드
	 * @return 사용자 권한 상세
	 * @throws Exception
	 */
	@Cacheable(value = "userAuth", keyGenerator = "urlCacheKeyGenerator")
	public Map<String, String> findUserAuthrt(String userId, String menuUrl, String menuMethod) throws Exception {
		List<Map<String, String>> errorList = new ArrayList<Map<String, String>>();
		if (ObjectUtils.isEmpty(userId)) {
			errorList.add(Map.of("message", "VALID_0001", "{field}", "userId"));
		}
		if (ObjectUtils.isEmpty(menuUrl)) {
			errorList.add(Map.of("message", "VALID_0001", "{field}", "menuUrl"));
		}
		if (ObjectUtils.isEmpty(menuUrl)) {
			errorList.add(Map.of("message", "VALID_0001", "{field}", "menuMethod"));
		}
		if (!ObjectUtils.isEmpty(errorList)) {
			throw new CustomExceptionDTO(errorList, HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		return authrtQueryRepository.findUserAuthrt(userId, menuUrl, menuMethod);
	}
}