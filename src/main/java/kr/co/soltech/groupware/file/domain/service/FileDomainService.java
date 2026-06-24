
package kr.co.soltech.groupware.file.domain.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.service.CmmnCdQueryService;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;

/***
 * 파일 도메인 서비스 클래스
 */
@Service
@RequiredArgsConstructor
public class FileDomainService {
	/***
	 * 공통코드 어플리케이션 Query 서비스 클래스
	 */
	private final CmmnCdQueryService cmmnCdClsfQueryService;

	/***
	 * 파일 업로드/다운로드 기본 경로
	 */
	@Qualifier("groupwareFileDirectory")
	private final File groupwareFileDirectory;

	/***
	 * 파일 관련 기본 경로 가져오기
	 * 
	 * @return 파일 관련 기본 경로
	 * @throws Exception
	 */
	public String getDefaultFilePath() throws Exception {
		return groupwareFileDirectory.getAbsolutePath();
	}

	/***
	 * 허용 확장자 목록 조회
	 * @param domainNm : 도메인명
	 * @return
	 * @throws Exception
	 */
	public List<String> srchSupportExtensionList(String domainNm) throws Exception {
		return cmmnCdClsfQueryService.srchSupportExtn(CmmnCdSrchQuery.builder().cmmnCdId(domainNm).build());
	}

	/***
	 * 업로드 파일 목록으로 파일 등록/수정 Command DTO 레코드 목록 생성
	 * @param multipartFileList 업로드 파일 목록
	 * @param domainNm 도메인명
	 * @return 파일 등록/수정 Command DTO 레코드 목록
	 * @throws Exception
	 */
	public List<FileUpsertCommand> multipartToUpsertCommand(List<MultipartFile> multipartFileList, String domainNm) throws Exception {
		List<FileUpsertCommand> fileCommandDtoList = new ArrayList<FileUpsertCommand>();
		List<String> supportExtensionList = srchSupportExtensionList(domainNm);
		for (MultipartFile multipartFile : multipartFileList) {
			String originalFilename = multipartFile.getOriginalFilename();
			if (!ObjectUtils.isEmpty(originalFilename)) {
				try {
					String fileName = SoltechUtils.changeFileName(multipartFile.getOriginalFilename(), null,
							supportExtensionList);
					String fileExtension = SoltechUtils.parseExtensionName(multipartFile.getOriginalFilename());
					String filePath = getDefaultFilePath() + File.separator + fileName;
					File newFile = new File(filePath);
					multipartFile.transferTo(newFile);
					fileCommandDtoList.add(FileUpsertCommand.builder().fileId(SoltechUtils.createEncodeId())
							.dmnClsfId(domainNm).fileNm(fileName).filePath(filePath)
							.orgnflNm(multipartFile.getOriginalFilename()).fileExtnNm(fileExtension)
							.fileSz(multipartFile.getSize()).fileMimeType(multipartFile.getContentType()).build());
				} catch (IllegalArgumentException uoe) {
					throw CustomExceptionDTO.of("VALID_0005", originalFilename, HttpStatus.BAD_REQUEST.value(),
							new BadRequestException(uoe.getMessage()));
				}
			}

		}

		return fileCommandDtoList;
	}
}