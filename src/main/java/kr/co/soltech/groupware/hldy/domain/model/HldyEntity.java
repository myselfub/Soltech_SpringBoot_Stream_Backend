package kr.co.soltech.groupware.hldy.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.global.model.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 휴일 엔티티 클래스
 */
@Comment("휴일 테이블")
@Entity(name = "HLDY_TABLE")
@Table(name = "hldy_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class HldyEntity extends BaseEntity implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 엔티티 ID 클래스
	 */
	@EmbeddedId
	private HldyId id;

	/***
	 * 휴일 명
	 */
	@Column(length = 50, nullable = false)
	@Comment("휴일 명")
	private String hldyNm;

	/*** 휴일 비고 */
	@Column(length = 400)
	@Comment("휴일 비고")
	private String hldyRmrk;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.id.preCommand();
	}
}