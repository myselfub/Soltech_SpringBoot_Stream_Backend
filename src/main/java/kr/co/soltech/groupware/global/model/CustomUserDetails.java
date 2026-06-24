package kr.co.soltech.groupware.global.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import kr.co.soltech.groupware.user.presentation.dto.UserLoginResponse;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

/***
 * 스프링 시큐리티 사용자 모델 DTO
 */
@RequiredArgsConstructor
@Getter
@ToString
public class CustomUserDetails implements UserDetails {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 사용자 로그인 응답 DTO 클래스
	 */
	private final UserLoginResponse user;

	/***
	 * 권한 가져오기
	 */
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		List<String> authrtSeCdList = new ArrayList<String>();
		authrtSeCdList.add("AUTHRT_" + user.getUserAuthrtSeCd());

		return authrtSeCdList.stream().map(cd -> new SimpleGrantedAuthority(cd)).collect(Collectors.toList());
	}

	/***
	 * 패스워드 가져오기
	 */
	@Override
	public String getPassword() {
		return user.getUserPw();
	}

	/***
	 * ID 가져오기
	 */
	@Override
	public String getUsername() {
		return user.getUserId();
	}
}