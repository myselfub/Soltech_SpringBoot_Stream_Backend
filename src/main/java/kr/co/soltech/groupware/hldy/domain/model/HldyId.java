package kr.co.soltech.groupware.hldy.domain.model;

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
 * 휴일 엔티티 ID 클래스
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class HldyId implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 휴일 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("휴일 일자")
	private String hldyYmd;

	/***
	 * 휴일 일자 순번
	 */
	@Column(length = 4, nullable = false)
	@Comment("휴일 일자 순번")
	private int hldyYmdSn;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	public void preCommand() {
		this.hldyYmd = hldyYmd == null ? "" : SoltechUtils.parseDateToString(hldyYmd, "yyyy-MM-dd");
	}
}