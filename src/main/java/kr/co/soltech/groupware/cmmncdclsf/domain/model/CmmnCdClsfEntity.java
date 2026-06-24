package kr.co.soltech.groupware.cmmncdclsf.domain.model;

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
 * 공통코드 분류 엔티티 클래스
 */
@Comment("공통코드 분류 테이블")
@Entity(name = "CMMN_CD_CLSF_TABLE")
@Table(name = "cmmn_cd_clsf_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class CmmnCdClsfEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@Id
	@Column(name = "cmmnCdClsfId", length = 20, nullable = false)
	@Comment("공통코드 분류 ID")
	private String cmmnCdClsfId;

	/***
	 * 공통코드 분류 명
	 */
	@Column(length = 40, nullable = false)
	@Comment("공통코드 분류 명")
	private String cmmnCdClsfNm;

	/***
	 * 공통코드 분류 설명
	 */
	@Column(length = 500)
	@Comment("공통코드 분류 설명")
	private String cmmnCdClsfExpln;

	/***
	 * 공통코드 분류 사용자정의 값1
	 */
	@Column(length = 400)
	@Comment("공통코드 분류 사용자정의 값1")
	private String cmmnCdClsfUserDfnVl1;
}