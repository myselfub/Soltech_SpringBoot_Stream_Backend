package kr.co.soltech.groupware.msg.domain.model;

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
 * 메세지 엔티티 ID 클래스
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class MsgId implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 언어
	 */
	@Column(length = 5, nullable = false)
	@Comment("메세지 언어")
	private String msgLang;

	/***
	 * 메세지 분류
	 */
	@Column(length = 20, nullable = false)
	@Comment("메세지 분류")
	private String msgClsf;

	/***
	 * 메세지 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("메세지 코드")
	private String msgCd;
}