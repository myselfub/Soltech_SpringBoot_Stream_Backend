package kr.co.soltech.groupware.cmmncd.domain.model;

import java.io.Serializable;

import org.hibernate.annotations.Comment;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

/***
 * 공통코드 엔티티 ID 클래스
 * ----------------------------------------------------------------------
 * <p>
 * VALID 어노테이션(@NotBlank 등)의 동작
 * </p>
 * <ul>
 * <li>1. msg_table의 msg_clsf 중에서 분류코드(VALID, FIELD)를 가져옴.</li>
 * <li>2. VALID 어노테이션의 message속성과 분류코드(VAILD)의 msg_cd가 같은 것을 찾음.</li>
 * <li>3. 클래스의 필드명과 동일한 분류코드(FIELD)의 msg_cd가 같은 것을 찾음.</li>
 * <li>4. 분류코드(VAILD)의 msg_cn에 {field}이 있으면, 분류코드(FIELD)의 msg_cn으로 변환.</li>
 * <li>5. {0}, {1}, {2}도 존재하면, msg_user_dfn_vl1, msg_user_dfn_vl2,
 * msg_user_dfn_vl3로 각각 변환</li>
 * <li>6. 동일한 값이 없으면, 메세지 그대로 표출</li>
 * </ul>
 * <table border="1">
 * <caption>공통 코드 목록</caption>
 * <thead>
 * <tr>
 * <th>msg_lang</th>
 * <th>msg_clsf</th>
 * <th>msg_cd</th>
 * <th>msg_nm</th>
 * <th>msg_cn</th>
 * </tr>
 * </thead> <tbody>
 * <tr>
 * <td>ko</td>
 * <td>VALID</td>
 * <td>VALID_0001</td>
 * <td>공백</td>
 * <td>{field}은(는) 공백일 수 없습니다.</td>
 * </tr>
 * <tr>
 * <td>ko</td>
 * <td>FIELD</td>
 * <td>cmmnCdClsfId</td>
 * <td>공통코드분류ID</td>
 * <td>공통코드분류ID</td>
 * </tr>
 * </tbody>
 * </table>
 * <p>
 * => 공통코드분류ID은(는) 공백일 수 없습니다.
 * </p>
 * ----------------------------------------------------------------------
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class CmmnCdId implements Serializable {
	/***
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 공통코드 분류 ID
	 */
	@Column(name = "cmmnCdClsfId", columnDefinition = "", length = 20, nullable = false)
	@Comment("공통코드 분류 ID")
	private String cmmnCdClsfId;

	/***
	 * 공통코드 ID
	 */
	@Column(length = 20, nullable = false)
	@Comment("공통코드 ID")
	private String cmmnCdId;
}