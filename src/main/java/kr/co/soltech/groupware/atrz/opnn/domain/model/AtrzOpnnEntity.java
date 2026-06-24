package kr.co.soltech.groupware.atrz.opnn.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.global.model.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 결재 의견 엔티티 클래스
 */
@Comment("결재 의견 테이블")
@Entity(name = "ATRZ_OPNN_TABLE")
@Table(name = "atrz_opnn_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder
public class AtrzOpnnEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 의견 ID
	 */
	@Id
	@Column(length = 20, nullable = false)
	@Comment("의견 ID")
	private String opnnId;

	/***
	 * 의견 상위 ID
	 */
	@Column(length = 20)
	@Comment("의견 상위 ID")
	private String opnnUpId;

	/***
	 * 문서 번호
	 */
	@Column(length = 10, nullable = false)
	@Comment("문서 번호")
	private String docNo;

	/***
	 * 의견 내용
	 */
	@Column(length = 400, nullable = false)
	@Comment("의견 내용")
	private String opnnCn;
}