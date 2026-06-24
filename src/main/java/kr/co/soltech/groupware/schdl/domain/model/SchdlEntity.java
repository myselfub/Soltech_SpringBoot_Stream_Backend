package kr.co.soltech.groupware.schdl.domain.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.global.model.BaseEntity;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 일정 엔티티 클래스
 */
@Comment("일정 테이블")
@Entity(name = "SCHDL_TABLE")
@Table(name = "schdl_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class SchdlEntity extends BaseEntity implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 일정 ID
	 */
	@Id
	@Column(length = 20, nullable = false)
	@Comment("일정 ID")
	private String schdlId;

	/***
	 * 일정 사용자 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("일정 사용자 ID")
	private String schdlUserId;

	/***
	 * 일정 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("일정 구분 코드")
	private String schdlSeCd;

	/***
	 * 일정 제목
	 */
	@Column(length = 100, nullable = false)
	@Comment("일정 제목")
	private String schdlTtl;

	/***
	 * 일정 내용
	 */
	@Column(length = 500)
	@Comment("일정 내용")
	private String schdlCn;

	/***
	 * 일정 시작 일시
	 */
	@Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE", nullable = false)
	@Comment("일정 시작 일시")
	private LocalDateTime schdlBgngDt;

	/***
	 * 일정 종료 일시
	 */
	@Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE", nullable = false)
	@Comment("일정 종료 일시")
	private LocalDateTime schdlEndDt;

	/***
	 * 일정 공개 여부
	 */
	@Enumerated(EnumType.STRING)
	@Builder.Default
	@Column(columnDefinition = "CHAR(1) DEFAULT 'Y'", nullable = false)
	@Comment("일정 공개 여부")
	private YesNoTypeEnum schdlRlsYn = YesNoTypeEnum.Y;
}