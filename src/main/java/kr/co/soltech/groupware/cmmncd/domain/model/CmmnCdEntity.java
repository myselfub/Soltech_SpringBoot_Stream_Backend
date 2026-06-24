package kr.co.soltech.groupware.cmmncd.domain.model;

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
 * 공통코드 엔티티 클래스
 */
@Comment("공통코드 테이블")
@Entity(name = "CMMN_CD_TABLE")
@Table(name = "cmmn_cd_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
/*
 * @Data
 * 
 * @IdClass(CmmnCdId.class)
 * 
 * @EqualsAndHashCode(callSuper = false)
 * 
 * @Table(name = "cmmn_cd_table", uniqueConstraints = @UniqueConstraint(name =
 * "uk_cmmn_cd_table", columnNames = { "cmmn_cd_clsf", "cmmn_cd" }))
 */
public class CmmnCdEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 엔티티 ID 클래스
	 */
	@EmbeddedId
	// @JsonUnwrapped
	private CmmnCdId id;

	/***
	 * 공통코드 명
	 */
	@Column(length = 40, nullable = false)
	@Comment("공통코드 명")
	private String cmmnCdNm;

	/***
	 * 공통코드 설명
	 */
	@Column(length = 200)
	@Comment("공통코드 설명")
	private String cmmnCdExpln;

	/***
	 * 공통코드 상위 분류 ID
	 */
	@Column(length = 20)
	@Comment("공통코드 상위 분류 ID")
	private String cmmnCdUpClsfId;

	/***
	 * 공통코드 상위 ID
	 */
	@Column(length = 20)
	@Comment("공통코드 상위 ID")
	private String cmmnCdUpId;

	/***
	 * 공통코드 사용자정의 값1
	 */
	@Column(length = 400)
	@Comment("공통코드 사용자정의 값1")
	private String cmmnCdUserDfnVl1;

	/***
	 * 공통코드 사용자정의 값2
	 */
	@Column(length = 400)
	@Comment("공통코드 사용자정의 값2")
	private String cmmnCdUserDfnVl2;

	/***
	 * 공통코드 사용자정의 값3
	 */
	@Column(length = 400)
	@Comment("공통코드 사용자정의 값3")
	private String cmmnCdUserDfnVl3;

	/***
	 * 공통코드 정렬 번호
	 */
	@Column(length = 4, nullable = false)
	@Comment("공통코드 정렬 번호")
	private int cmmnCdSortNo;
}