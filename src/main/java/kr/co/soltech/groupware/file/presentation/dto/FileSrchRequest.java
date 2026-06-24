package kr.co.soltech.groupware.file.presentation.dto;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.global.model.BaseSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/***
 * 파일 목록 조회 Request DTO 클래스
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileSrchRequest implements BaseSerializer {
	/**
	 * 직렬화 UID
	 */
	private static final long serialVersionUID = 1L;

	/***
	 * 파일 ID
	 */
	private String id;

	/***
	 * 도메인 분류 ID
	 */
	private String domainClsfId;

	/***
	 * 파일 명
	 */
	private String name;

	/***
	 * 파일 확장자 명
	 */
	private String extensionName;

	/***
	 * 파일 크기
	 */
	private long size;

	/***
	 * 등록자 ID
	 */
	private String registId;

	/***
	 * 등록 일자
	 */
	private String registDate;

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
		this.registDate = registDate == null ? "" : SoltechUtils.parseDateToString(registDate, "yyyyMMdd HHmmss");
	}

	/***
	 * {@link FileSrchRequest} to {@link FileSrchQuery}
	 * 
	 * @return 파일 목록 조회 Query DTO 레코드
	 */
	public FileSrchQuery toQuery() {
		return FileSrchQuery.builder().fileId(id).dmnClsfId(domainClsfId).fileNm(name).fileExtnNm(extensionName)
				.fileSz(size).rgtrId(registId).regDt(registDate).build();
	}
}