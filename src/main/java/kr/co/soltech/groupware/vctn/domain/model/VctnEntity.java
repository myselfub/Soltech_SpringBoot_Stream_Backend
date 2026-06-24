package kr.co.soltech.groupware.vctn.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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
 * 휴가 엔티티 클래스
 */
@Comment("휴가 테이블")
@Entity(name = "VCTN_TABLE")
@Table(name = "vctn_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class VctnEntity extends BaseEntity implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴가 엔티티 ID 클래스
	 */
	@EmbeddedId
	private VctnId id;

	/***
	 * 휴가 종료 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("휴가 종료 일자")
	private String vctnEndYmd;

	/***
	 * 휴가 사용 수
	 */
	@Column(precision = 6, scale = 3, nullable = false)
	@Comment("휴가 사용 수")
	private BigDecimal vctnUseCnt;

	/***
	 * 결재 문서 번호
	 */
	@Column(length = 10)
	@Comment("결재 문서 번호")
	private String atrzDocNo;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.id.preCommand();
		this.vctnEndYmd = vctnEndYmd == null ? "" : SoltechUtils.parseDateToString(vctnEndYmd, "yyyyMMdd");
	}
}