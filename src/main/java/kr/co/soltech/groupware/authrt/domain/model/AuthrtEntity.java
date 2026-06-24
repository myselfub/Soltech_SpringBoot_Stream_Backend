package kr.co.soltech.groupware.authrt.domain.model;

import java.io.Serializable;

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
 * 권한 엔티티 클래스
 */
@Comment("권한 테이블")
@Entity(name = "AUTHRT_TABLE")
@Table(name = "authrt_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class AuthrtEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 권한 엔티티 ID 클래스
	 */
	@EmbeddedId
	private AuthrtId id;

	/***
	 * 권한 시작 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("권한 시작 일자")
	private String authrtBgngYmd;

	/***
	 * 권한 종료 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("권한 종료 일자")
	private String authrtEndYmd;

	/***
	 * 메소드 리스트
	 */
	@Column(length = 100)
	@Comment("메소드 리스트")
	private String mthdList;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.authrtBgngYmd = authrtBgngYmd == null ? ""
				: SoltechUtils.parseDateToString(authrtBgngYmd, "yyyyMMdd");
		this.authrtEndYmd = authrtEndYmd == null ? "" : SoltechUtils.parseDateToString(authrtEndYmd, "yyyyMMdd");
	}
}