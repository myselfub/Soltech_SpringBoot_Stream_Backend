package kr.co.soltech.groupware.atrz.domain.model;

import java.io.Serializable;
import java.util.Map;

import org.hibernate.annotations.Comment;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/***
 * 결재 엔티티 클래스
 */
@Comment("결재 테이블")
@Entity(name = "ATRZ_TABLE")
@Table(name = "atrz_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder
public class AtrzEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 문서 번호
	 */
	@Id
	@Column(length = 10, nullable = false)
	@Comment("문서 번호")
	private String docNo;

	/***
	 * 문서 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("문서 구분 코드")
	private String docSeCd;

	/***
	 * 기안 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("기안 일자")
	private String drftYmd;

	/***
	 * 기안자 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("기안자 ID")
	private String drftrId;

	/***
	 * 문서 제목
	 */
	@Column(length = 100, nullable = false)
	@Comment("문서 제목")
	private String docTtl;

	/***
	 * 결재 데이터
	 * 
	 * { atrz_user1(결재자1): { date: "", emp_no: empNo }, atrz_user2(결재자2): { date:
	 * "", emp_no: empNo }, ... rfrnc_user1(참조자1): { date: "", emp_no: empNo }, ...
	 * cprt_user1(협조자1): { date: "", emp_no: empNo }, ... content1(내용): content }
	 */
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "JSONB")
	@Comment("결재 데이터")
	private Map<String, Object> atrzData;

	/***
	 * 결재 상태 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("결재 상태 구분 코드")
	private String atrzSttsSeCd;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.drftYmd = drftYmd == null ? "" : SoltechUtils.parseDateToString(drftYmd, "yyyyMMdd");
		this.atrzData = SoltechUtils.convertResultMap(atrzData, "yyyyMMdd", "HHmmss");
	}
}