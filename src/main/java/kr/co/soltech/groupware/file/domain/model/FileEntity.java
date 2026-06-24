package kr.co.soltech.groupware.file.domain.model;

import java.io.Serializable;
import java.math.BigInteger;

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
 * 파일 엔티티 클래스
 */
@Comment("파일 테이블")
@Entity(name = "FILE_TABLE")
@Table(name = "file_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString(callSuper = true)
@SuperBuilder(toBuilder = true)
public class FileEntity extends BaseEntity implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 파일 ID
	 */
	@Id
	@Column(length = 20, nullable = false)
	@Comment("파일 ID")
	private String fileId;

	/***
	 * 도메인 분류 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("도메인 분류 ID")
	private String dmnClsfId;

	/***
	 * 파일 명
	 */
	@Column(length = 100, nullable = false)
	@Comment("파일 명")
	private String fileNm;

	/***
	 * 파일 경로
	 */
	@Column(length = 512, nullable = false)
	@Comment("파일 경로")
	private String filePath;

	/***
	 * 원파일 명
	 */
	@Column(length = 100, nullable = false)
	@Comment("원파일 명")
	private String orgnflNm;

	/***
	 * 파일 확장자 명
	 */
	@Column(length = 20)
	@Comment("파일 확장자 명")
	private String fileExtnNm;

	/***
	 * 파일 크기
	 */
	@Column(precision = 13, scale = 0)
	@Comment("파일 크기")
	private BigInteger fileSz;

	/***
	 * 파일 MIME 유형
	 */
	@Column(length = 100)
	@Comment("파일 MIME 유형")
	private String fileMimeType;
}