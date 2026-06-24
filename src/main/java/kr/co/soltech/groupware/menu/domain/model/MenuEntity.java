package kr.co.soltech.groupware.menu.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import kr.co.soltech.groupware.common.util.SoltechUtils;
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
 * 메뉴 엔티티 클래스
 */
@Comment("메뉴 테이블")
@Entity(name = "MENU_TABLE")
@Table(name = "menu_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class MenuEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메뉴 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("메뉴 ID")
	@Id
	private String menuId;

	/***
	 * 메뉴 명
	 */
	@Column(length = 40, nullable = false)
	@Comment("메뉴 명")
	private String menuNm;

	/***
	 * 메뉴 설명
	 */
	@Column(length = 200)
	@Comment("메뉴 설명")
	private String menuExpln;

	/***
	 * 메뉴 URL
	 */
	@Column(length = 100)
	@Comment("메뉴 URL")
	private String menuUrl;

	/***
	 * 상위 메뉴 ID
	 */
	@Column(length = 10)
	@Comment("상위 메뉴 ID")
	private String upMenuId;

	/***
	 * 메뉴 깊이
	 */
	@Column(length = 4)
	@Comment("메뉴 깊이")
	private int menuDpth;

	/***
	 * 메뉴 API 여부
	 */
	@Enumerated(EnumType.STRING)
	@Builder.Default
	@Column(columnDefinition = "CHAR(1) DEFAULT 'Y'", nullable = false)
	@Comment("메뉴 API 여부")
	private YesNoTypeEnum menuApiYn = YesNoTypeEnum.Y;

	/***
	 * 메뉴 팝업 여부
	 */
	@Enumerated(EnumType.STRING)
	@Builder.Default
	@Column(columnDefinition = "CHAR(1) DEFAULT 'N'", nullable = false)
	@Comment("메뉴 팝업 여부")
	private YesNoTypeEnum menuPopupYn = YesNoTypeEnum.N;

	/***
	 * 메뉴 사용자정의 값
	 */
	@Column(length = 200)
	@Comment("메뉴 사용자정의 값")
	private String menuUserDfnVl;

	/***
	 * 메뉴 시작 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("메뉴 시작 일자")
	private String menuBgngYmd;

	/***
	 * 메뉴 종료 일자
	 */
	@Column(length = 8, nullable = false)
	@Comment("메뉴 종료 일자")
	private String menuEndYmd;

	/***
	 * 메뉴 순번
	 */
	@Column(length = 8, nullable = false)
	@Comment("메뉴 순번")
	private String menuSn;

	/***
	 * 데이터베이스 작업전 날짜 포맷 변환
	 */
	@PrePersist
	@PreUpdate
	public void preCommand() {
		this.menuBgngYmd = menuBgngYmd == null ? "" : SoltechUtils.parseDateToString(menuBgngYmd, "yyyyMMdd");
		this.menuEndYmd = menuEndYmd == null ? "" : SoltechUtils.parseDateToString(menuEndYmd, "yyyyMMdd");
	}
}