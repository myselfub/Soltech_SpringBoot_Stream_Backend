package kr.co.soltech.groupware.user.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.user.application.dto.UserDelCommand;
import kr.co.soltech.groupware.user.application.dto.UserFindQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.user.application.dto.UserUpsertCommand;
import kr.co.soltech.groupware.user.domain.model.UserEntity;

/***
 * 사용자 매퍼 클래스
 */
@Component
public class UserMapper {
	/***
	 * {@link UserSrchQuery} to {@link UserEntity}
	 * 
	 * @param dto {@link UserSrchQuery} 사용자 목록 조회 Query DTO 레코드
	 * @return {@link UserEntity} 사용자 엔티티 클래스
	 */
	public UserEntity of(UserSrchQuery dto) {
		return UserEntity.builder().userId(dto.userId()).userEmpNo(dto.userEmpNo()).userNm(dto.userNm())
				.userBrthYmd(dto.userBrthYmd()).userJncmpYmd(dto.userJncmpYmd()).userDeptSeCd(dto.userDeptSeCd())
				.userJbgdSeCd(dto.userJbgdSeCd()).userAuthrtSeCd(dto.userAuthrtSeCd()).build();
	}

	/***
	 * {@link UserFindQuery} to {@link UserEntity}
	 * 
	 * @param dto {@link UserFindQuery} 사용자 상세 조회 Query DTO 레코드
	 * @return {@link UserEntity} 사용자 엔티티 클래스
	 */
	public UserEntity of(UserFindQuery dto) {
		return UserEntity.builder().userId(dto.userId()).build();
	}

	/***
	 * {@link UserUpsertCommand} to {@link UserEntity}
	 * 
	 * @param dto {@link UserUpsertCommand} 사용자 등록/수정 Command DTO 레코드
	 * @return {@link UserEntity} 사용자 엔티티 클래스
	 */
	public UserEntity of(UserUpsertCommand dto) {
		return UserEntity.builder().userId(dto.userId()).userPw(dto.userPw()).userEmpNo(dto.userEmpNo())
				.userNm(dto.userNm()).userHpNo(dto.userHpNo()).userEml(dto.userEml()).userAddr(dto.userAddr())
				.userBrthYmd(dto.userBrthYmd()).userPhotoFilePath(dto.userPhotoFilePath())
				.userJncmpYmd(dto.userJncmpYmd()).userOfcTelno(dto.userOfcTelno()).userAtdcId(dto.userAtdcId())
				.userDeptSeCd(dto.userDeptSeCd()).userJbgdSeCd(dto.userJbgdSeCd()).userAuthrtSeCd(dto.userAuthrtSeCd())
				.build();
	}

	/***
	 * {@link UserDelCommand} to {@link UserEntity}
	 * 
	 * @param dto {@link UserDelCommand} 사용자 삭제 Command DTO 레코드
	 * @return {@link UserEntity} 사용자 엔티티 클래스
	 */
	public UserEntity of(UserDelCommand dto) {
		return UserEntity.builder().userId(dto.userId()).build();
	}
}