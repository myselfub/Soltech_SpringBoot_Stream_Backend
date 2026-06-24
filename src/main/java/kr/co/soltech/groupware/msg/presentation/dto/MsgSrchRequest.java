package kr.co.soltech.groupware.msg.presentation.dto;

import kr.co.soltech.groupware.global.model.BaseSerializer;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 메세지 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MsgSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 메세지 언어
	 */
	private String lang;

	/***
	 * 메세지 분류
	 */
	private String clsf;

	/***
	 * 메세지 코드
	 */
	private String code;

	/***
	 * 메세지 명
	 */
	private String name;

	/***
	 * 직렬화
	 */
	@Override
	public void serialize() {
	}

	/***
	 * 역직렬화
	 */
	@Override
	public void deserialize() {
	}

	/***
	 * {@link MsgSrchRequest} to {@link MsgSrchQuery}
	 * 
	 * @return 메세지 목록 조회 Query DTO 레코드
	 */
	public MsgSrchQuery toQuery() {
		return MsgSrchQuery.builder().msgLang(lang).msgClsf(clsf).msgCd(code).msgNm(name).build();
	}
}