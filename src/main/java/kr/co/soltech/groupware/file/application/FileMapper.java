package kr.co.soltech.groupware.file.application;

import java.math.BigInteger;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.file.application.dto.FileDelCommand;
import kr.co.soltech.groupware.file.application.dto.FileFindQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.file.domain.model.FileEntity;

/***
 * 파일 매퍼 클래스
 */
@Component
public class FileMapper {
	/***
	 * {@link FileSrchQuery} to {@link FileEntity}
	 * 
	 * @param dto : 파일 목록 조회 Query DTO 레코드
	 * @return 파일 엔티티 클래스
	 */
	public FileEntity of(FileSrchQuery dto) {
		return FileEntity.builder().fileId(dto.fileId()).dmnClsfId(dto.dmnClsfId()).fileNm(dto.fileNm())
				.fileExtnNm(dto.fileExtnNm()).fileSz(BigInteger.valueOf(dto.fileSz())).rgtrId(dto.rgtrId())
				.regDt(SoltechUtils.parseDateTime(dto.regDt())).build();
	}

	/***
	 * {@link FileFindQuery} to {@link FileEntity}
	 * 
	 * @param dto : 파일 상세 조회 Query DTO 레코드
	 * @return 파일 엔티티 클래스
	 */
	public FileEntity of(FileFindQuery dto) {
		return FileEntity.builder().fileId(dto.fileId()).build();
	}

	/***
	 * {@link FileUpsertCommand} to {@link FileEntity}
	 * 
	 * @param dto : 파일 등록/수정 Command DTO 레코드
	 * @return 파일 엔티티 클래스
	 */
	public FileEntity of(FileUpsertCommand dto) {
		return FileEntity.builder().fileId(dto.fileId()).dmnClsfId(dto.dmnClsfId()).fileNm(dto.fileNm())
				.filePath(dto.filePath()).orgnflNm(dto.orgnflNm()).fileExtnNm(dto.fileExtnNm())
				.fileSz(BigInteger.valueOf(dto.fileSz())).fileMimeType(dto.fileMimeType()).build();
	}

	/***
	 * {@link FileDelCommand} to {@link FileEntity}
	 * 
	 * @param dto : 파일 삭제 Command DTO 레코드
	 * @return 파일 엔티티 클래스
	 */
	public FileEntity of(FileDelCommand dto) {
		return FileEntity.builder().fileId(dto.fileId()).build();
	}
}