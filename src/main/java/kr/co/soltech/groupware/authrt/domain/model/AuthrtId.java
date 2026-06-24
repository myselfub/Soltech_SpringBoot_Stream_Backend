package kr.co.soltech.groupware.authrt.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

/***
 * 권한 엔티티 ID 클래스
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class AuthrtId implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("권한 구분 코드")
	private String authrtSeCd;

	/***
	 * 메뉴 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("메뉴 ID")
	private String menuId;
}