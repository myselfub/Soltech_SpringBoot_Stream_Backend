package kr.co.soltech.groupware.atdc.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

/***
 * 근태 엔티티 ID 클래스
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class AtdcId implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 근태 사용자 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("근태 사용자 ID")
	private String atdcUserId;

	/***
	 * 근태 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("근태 일자")
	private String atdcYmd;

	/***
	 * 근태 시각
	 */
	@Column(length = 6, nullable = false)
	@Comment("근태 시각")
	private String atdcTm;

	/***
	 * 근태 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("근태 구분 코드")
	private String atdcSeCd;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	public void preCommand() {
		this.atdcYmd = atdcYmd == null ? "" : SoltechUtils.parseDateToString(atdcYmd, "yyyyMMdd");
		this.atdcTm = atdcTm == null ? "" : SoltechUtils.parseDateToString(atdcTm, "HHmmss");
	}
}