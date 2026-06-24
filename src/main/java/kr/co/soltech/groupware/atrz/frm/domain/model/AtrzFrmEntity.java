package kr.co.soltech.groupware.atrz.frm.domain.model;

import java.io.Serializable;
import java.util.Map;

import org.hibernate.annotations.Comment;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
 * 결재 양식 엔티티 클래스
 */
@Comment("결재 양식 테이블")
@Entity(name = "ATRZ_FRM_TABLE")
@Table(name = "atrz_frm_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder
public class AtrzFrmEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 구분 코드
	 */
	@Id
	@Column(length = 20, nullable = false)
	@Comment("문서 구분 코드")
	private String docSeCd;

	/***
	 * 결재 양식 데이터
	 */
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "JSONB")
	@Comment("결재 양식 데이터")
	private Map<String, Object> atrzFrmData;
}