package kr.co.soltech.groupware.authrt.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.authrt.application.dto.AuthrtDelCommand;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtFindQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtUpsertCommand;
import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;
import kr.co.soltech.groupware.authrt.domain.model.AuthrtId;

/***
 * 권한 매퍼 클래스
 */
@Component
public class AuthrtMapper {
	/***
	 * {@link AuthrtSrchQuery} to {@link AuthrtEntity}
	 * 
	 * @param dto : 권한 목록 조회 Query DTO 레코드
	 * @return 권한 엔티티 클래스
	 */
	public AuthrtEntity of(AuthrtSrchQuery dto) {
		return AuthrtEntity.builder().id(new AuthrtId(dto.authrtSeCd(), dto.menuId()))
				.authrtBgngYmd(dto.authrtBgngYmd()).authrtEndYmd(dto.authrtEndYmd()).mthdList(dto.mthdList()).build();
	}

	/***
	 * {@link AuthrtFindQuery} to {@link AuthrtEntity}
	 * 
	 * @param dto : 권한 상세 조회 Query DTO 레코드
	 * @return 권한 엔티티 클래스
	 */
	public AuthrtEntity of(AuthrtFindQuery dto) {
		return AuthrtEntity.builder().id(new AuthrtId(dto.authrtSeCd(), dto.menuId())).build();
	}

	/***
	 * {@link AuthrtUpsertCommand} to {@link AuthrtEntity}
	 * 
	 * @param dto : 권한 등록/수정 Command DTO 레코드
	 * @return 권한 엔티티 클래스
	 */
	public AuthrtEntity of(AuthrtUpsertCommand dto) {
		return AuthrtEntity.builder().id(new AuthrtId(dto.authrtSeCd(), dto.menuId()))
				.authrtBgngYmd(dto.authrtBgngYmd()).authrtEndYmd(dto.authrtEndYmd()).mthdList(dto.mthdList()).build();
	}

	/***
	 * {@link AuthrtDelCommand} to {@link AuthrtEntity}
	 * 
	 * @param dto : 권한 삭제 Command DTO 레코드
	 * @return 권한 엔티티 클래스
	 */
	public AuthrtEntity of(AuthrtDelCommand dto) {
		return AuthrtEntity.builder().id(new AuthrtId(dto.authrtSeCd(), dto.menuId())).build();
	}
}