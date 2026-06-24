package kr.co.soltech.groupware.user.presentation;

import java.util.ArrayList;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.global.model.CustomUserDetails;
import kr.co.soltech.groupware.global.service.CustomResponseAPI;
import kr.co.soltech.groupware.global.service.JwtProvider;
import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.application.service.UserQueryService;
import kr.co.soltech.groupware.user.presentation.dto.UserFindRequest;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginRequest;
import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserResponse;
import kr.co.soltech.groupware.user.presentation.dto.UserSrchRequest;
import lombok.RequiredArgsConstructor;

/***
 * 사용자 Query 컨트롤러 클래스
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserQueryController {
	/***
	 * 사용자 어플리케이션 Query 서비스 클래스
	 */
	private final UserQueryService userQueryService;

	/***
	 * 패스워드 인코더 인터페이스
	 */
	private final PasswordEncoder passwordEncoder;

	/***
	 * JWT 인증 프로바이더 클래스
	 */
	private final JwtProvider jwtProvider;

	/***
	 * 인증 처리 인터페이스
	 */
	private final AuthenticationManager authenticationManager;

	/***
	 * 사용자 목록 조회
	 * 
	 * @param dto           사용자 목록 조회 조건 ({@link UserSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @return 사용자 정보 목록 ({@link UserResponse})
	 * @throws Exception
	 */
	@GetMapping
	@CustomResponseAPI
	public Page<UserResponse> srchUser(@ModelAttribute @Validated UserSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		UserSrchQuery queryDTO = dto.toQuery();

		return userQueryService.srchUser(queryDTO, pageable);
	}

	/***
	 * 사용자 상세 조회
	 * 
	 * @param dto           사용자 상세 조회 조건 ({@link UserFindRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 사용자 정보 상세 ({@link UserResponse})
	 * @throws Exception
	 */
	@GetMapping("/dtl")
	@CustomResponseAPI
	public UserResponse findUser(@ModelAttribute @Validated UserFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		UserFindQuery queryDTO = dto.toQuery();

		return userQueryService.findUser(queryDTO);
	}

	/***
	 * 내 정보 상세 조회
	 * 
	 * @param dto           사용자 상세 조회 조건 ({@link UserFindRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return 내 사용자 정보 상세 ({@link UserResponse})
	 * @throws Exception
	 */
	@GetMapping("/my")
	@CustomResponseAPI
	public UserResponse findMyInfo(@ModelAttribute @Validated UserFindRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		String tokenUserId = jwtProvider.getUserId(request);
		if (ObjectUtils.isEmpty(tokenUserId)) {
			throw CustomExceptionDTO.of("ERROR_0002", HttpStatus.FORBIDDEN.value(),
					new AccessDeniedException("Unallowed user."));
		}
		dto.deserialize();
		dto.setId(tokenUserId);
		UserFindQuery queryDTO = dto.toQuery();

		return userQueryService.findUser(queryDTO);
	}

	/***
	 * 조직도 사용자 목록 조회
	 * 
	 * @param dto           사용자 목록 조회 조건 ({@link UserSrchRequest})
	 * @param pageable      페이징 정보
	 * @param bindingResult 검증 결과
	 * @return 사용자 정보 목록 ({@link UserResponse})
	 * @throws Exception
	 */
	@GetMapping("/ognz-chrt")
	@CustomResponseAPI
	public List<UserResponse> inqOgnzChrtUser(@ModelAttribute @Validated UserSrchRequest dto, Pageable pageable,
			BindingResult bindingResult) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		dto.deserialize();
		UserSrchQuery queryDTO = dto.toQuery();

		List<UserResponse> responseDTOList = userQueryService.srchUser(queryDTO, null).getContent();
		List<UserResponse> resultList = new ArrayList<UserResponse>();
		for (UserResponse responseDTO : responseDTOList) {
			resultList.add(responseDTO.toBuilder().userPw(null).userAuthrtSeCd(null).userAuthrtSeNm(null).userAtdcId(-1)
					.userEmpNo(null).build());
		}

		return resultList;
	}

	/***
	 * 로그인
	 * 
	 * @param dto           사용자 로그인 정보 ({@link UserFindRequest})
	 * @param bindingResult 검증 결과
	 * @param request       HTTP 요청
	 * @return JWT 토큰
	 * @throws Exception
	 */
	@PostMapping("/login")
	@CustomResponseAPI
	public String login(@RequestBody @Validated UserLoginRequest dto, BindingResult bindingResult,
			HttpServletRequest request) throws Exception {
		if (bindingResult.hasErrors()) {
			throw CustomExceptionDTO.of(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		UserDetails userDetails = null;

		try {
			Authentication auth = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(dto.getId(), dto.getPassword()));
			userDetails = ((CustomUserDetails) auth.getPrincipal());
			// userDetails = userService.loadUserByUsername(userModel.getUserId());
		} catch (AuthenticationException ae) {
			throw CustomExceptionDTO.of("ERROR_0004", HttpStatus.BAD_REQUEST.value(), ae);
		}

		if (userDetails == null) {
			// ID 없음
			throw CustomExceptionDTO.of("ERROR_0004", HttpStatus.BAD_REQUEST.value(),
					new BadCredentialsException("Invalid user information."));
		} else if (!passwordEncoder.matches(dto.getPassword(), userDetails.getPassword())) {
			// PW 틀림
			throw CustomExceptionDTO.of("ERROR_0004", HttpStatus.BAD_REQUEST.value(),
					new BadCredentialsException("Invalid user information."));
		}
		UserLoginResponse tokenUserDTO = ((CustomUserDetails) userDetails).getUser();
		tokenUserDTO.setUserIp(SoltechUtils.getClientIP(request));
		String token = jwtProvider.getToken(tokenUserDTO);

		return token;
	}
}