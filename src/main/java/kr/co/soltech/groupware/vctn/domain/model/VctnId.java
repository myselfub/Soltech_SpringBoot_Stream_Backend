package kr.co.soltech.groupware.vctn.domain.model;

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
 * 휴가 엔티티 ID 클래스
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class VctnId implements Serializable {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴가 사용자 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("휴가 사용자 ID")
	private String vctnUserId;

	/***
	 * 휴가 구분 코드
	 */
	@Column(length = 20, nullable = false)
	@Comment("휴가 구분 코드")
	private String vctnSeCd;

	/***
	 * 휴가 시작 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("휴가 시작 일자")
	private String vctnBgngYmd;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	public void preCommand() {
		this.vctnBgngYmd = vctnBgngYmd == null ? "" : SoltechUtils.parseDateToString(vctnBgngYmd, "yyyyMMdd");
	}
}