package kr.co.soltech.groupware.msg.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.global.model.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 메세지 엔티티 클래스
 */
@Comment("메세지 테이블")
@Entity(name = "MSG_TABLE")
@Table(name = "msg_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class MsgEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 엔티티 ID 클래스
	 */
	@EmbeddedId
	private MsgId id;

	/***
	 * 메세지 명
	 */
	@Column(length = 50, nullable = false)
	@Comment("메세지 명")
	private String msgNm;

	/***
	 * 메세지 내용
	 */
	@Column(length = 400)
	@Comment("메세지 내용")
	private String msgCn;

	/***
	 * 메세지 사용자정의 값1
	 */
	@Column(length = 100)
	@Comment("메세지 사용자정의 값1")
	private String msgUserDfnVl1;

	/***
	 * 메세지 사용자정의 값2
	 */
	@Column(length = 100)
	@Comment("메세지 사용자정의 값2")
	private String msgUserDfnVl2;

	/***
	 * 메세지 사용자정의 값3
	 */
	@Column(length = 100)
	@Comment("메세지 사용자정의 값3")
	private String msgUserDfnVl3;

	/***
	 * 메세지 사용자정의 값4
	 */
	@Column(length = 100)
	@Comment("메세지 사용자정의 값4")
	private String msgUserDfnVl4;
}