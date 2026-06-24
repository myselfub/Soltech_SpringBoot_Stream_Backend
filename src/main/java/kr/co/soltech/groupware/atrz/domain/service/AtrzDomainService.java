package kr.co.soltech.groupware.atrz.domain.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.atrz.application.dto.AtrzUpsertCommand;
import kr.co.soltech.groupware.atrz.infrastructure.messaging.AtrzKafkaProducer;
import kr.co.soltech.groupware.atrz.presentation.dto.AtrzResponse;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.service.CmmnCdQueryService;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.file.domain.service.FileDomainService;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.hldy.application.service.HldyQueryService;
import lombok.RequiredArgsConstructor;

/***
 * 결재 도메인 서비스 클래스
 */
@Service
@RequiredArgsConstructor
public class AtrzDomainService {
	/***
	 * 필수 필드 목록
	 */
	private final String[] requiredFileds = { "atrz_info", "cprt_info", "rfrnc_info" };

	/***
	 * 필수 정보 목록
	 */
	private final String[] requiredInfos = { "aprvr_id", "atrz_dt" };

	/***
	 * 파일 도메인 서비스 클래스
	 */
	private final FileDomainService fileDomainService;

	/***
	 * 공통코드 어플리케이션 Query 서비스 클래스
	 */
	private final CmmnCdQueryService cmmnCdQueryService;

	/***
	 * 휴일 어플리케이션 Query 서비스 클래스
	 */
	private final HldyQueryService hldyQueryService;

	/***
	 * 결재 카푸카 생산 클래스
	 */
	private final AtrzKafkaProducer atrzKafkaProducer;

	/***
	 * 파일 등록/수정 Command DTO 레코드 목록 생성
	 * 
	 * @param dto      dto 결재 등록/수정 Command DTO 레코드
	 * @param domainNm 도메인명
	 * @return
	 * @throws Exception
	 */
	public List<FileUpsertCommand> createFileCommandDTO(AtrzUpsertCommand dto, String domainNm) throws Exception {
		return fileDomainService.multipartToUpsertCommand(dto.multipartFileList(), domainNm);
	}

	/***
	 * 파일 정보 설정
	 * 
	 * @param dto                dto 결재 등록/수정 Command DTO 레코드
	 * @param fileCommandDTOList 파일 등록/수정 Command DTO 레코드 목록
	 * @return
	 * @throws Exception
	 */
	public AtrzUpsertCommand setFileInfo(AtrzUpsertCommand dto, List<FileUpsertCommand> fileCommandDTOList)
			throws Exception {
		Map<String, Object> atrzData = dto.atrzData();
		if (fileCommandDTOList.size() > 0 && ObjectUtils.isEmpty(atrzData)) {
			atrzData = new HashMap<String, Object>();
		}
		for (int idx = 1; idx < fileCommandDTOList.size() + 1; idx++) {
			Map<String, Object> fileInfo = SoltechUtils
					.convertMapObjectToMap(atrzData.getOrDefault("file_info" + idx, new HashMap<String, Object>()));
			fileInfo.put("file_id", fileCommandDTOList.get(idx - 1).fileId());
			fileInfo.put("file_nm", fileCommandDTOList.get(idx - 1).orgnflNm());
			fileInfo.put("file_mime_type", fileCommandDTOList.get(idx - 1).fileMimeType());
			atrzData.put("file_info" + idx, fileInfo);
		}

		return dto;
	}

	/***
	 * DTO의 Map을 카멜케이스에서 스네이크케이스로 변경
	 * 
	 * @param dto dto 결재 등록/수정 Command DTO 레코드
	 * @return
	 * @throws Exception
	 */
	public AtrzUpsertCommand camelToSnake(AtrzUpsertCommand dto) throws Exception {
		Map<String, Object> atrzData = dto.atrzData();
		boolean isCamelCase = false;
		if (!ObjectUtils.isEmpty(atrzData)) {
			for (String key : atrzData.keySet()) {
				if (!isCamelCase && key.matches(".*[A-Z].*")) {
					isCamelCase = true;
				}
				if (atrzData.get(key) instanceof Map) {
					Map<String, Object> atrzDataInner = SoltechUtils.convertMapObjectToMap(atrzData.get(key));
					if ((key.startsWith(requiredFileds[0]) || key.startsWith(requiredFileds[1]))
							&& !atrzDataInner.keySet().contains(requiredInfos[0])) {
						atrzDataInner.put(requiredInfos[0], "");
					}
					if ((key.startsWith(requiredFileds[0]) || key.startsWith(requiredFileds[1]))
							&& !atrzDataInner.keySet().contains(requiredInfos[1])) {
						atrzDataInner.put(requiredInfos[1], "");
					}
					for (String innerKey : atrzDataInner.keySet()) {
						if (!isCamelCase && innerKey.matches(".*[A-Z].*")) {
							isCamelCase = true;
						}
					}
				}
			}
		}
		if (isCamelCase) {
			dto = dto.toBuilder().atrzData(SoltechUtils.convertResultMap(atrzData, "yyyyMMdd", "HHmmss")).build();
		}

		return dto;
	}

	/***
	 * 결재 연계 DTO 생성
	 * 
	 * @param prdInfo
	 * @param docSeCd
	 * @param drftrId
	 * @param docNo
	 * @return 결재 연계 Command DTO 레코드
	 * @throws Exception
	 */
	private AtrzLinkCommand createAtrzLinkDTO(Map<String, Object> atrzData, String docSeCd, String drftrId,
			String docNo) throws Exception {
		if (ObjectUtils.isEmpty(atrzData) || ObjectUtils.isEmpty(docSeCd) || ObjectUtils.isEmpty(drftrId)
				|| ObjectUtils.isEmpty(docNo)) {
			return null;
		}
		if (ObjectUtils.isEmpty(atrzData.get("prd_info"))) {
			return null;
		}
		if (!(atrzData.get("prd_info") instanceof Map)) {
			return null;
		}

		Map<String, Object> prdInfo = SoltechUtils.convertMapObjectToMap(atrzData.get("prd_info"));

		CmmnCdSrchQuery cmmnQueryDTO = null;
		if (!ObjectUtils.isEmpty(prdInfo.get("vctn_cd"))) {
			cmmnQueryDTO = CmmnCdSrchQuery.builder().cmmnCdId(docSeCd).cmmnCdUserDfnVl2((String) prdInfo.get("vctn_cd"))
					.build();
		} else {
			cmmnQueryDTO = CmmnCdSrchQuery.builder().cmmnCdId(docSeCd).build();
		}
		Map<String, Object> atrzMapping = cmmnCdQueryService.srchAtrzMapping(cmmnQueryDTO);

		if (ObjectUtils.isEmpty(atrzMapping)) {
			return null;
		}

		Set<LocalDate> holidaysSet = hldyQueryService.srchHldy(HldySrchQuery.builder().build(), null).getContent()
				.stream().map(hldyResponse -> SoltechUtils.parseDateTime(hldyResponse.getHldyYmd()).toLocalDate())
				.collect(Collectors.toSet());

		String strPrdBgngYmd = (String) prdInfo.getOrDefault("prd_bgng_ymd", "");
		String strPrdEndYmd = (String) prdInfo.getOrDefault("prd_end_ymd", "");
		boolean containsHldy = (boolean) prdInfo.getOrDefault("contains_hldy", false);

		LocalDateTime prdBgngYmd = SoltechUtils.parseDateTime(strPrdBgngYmd).toLocalDate().atStartOfDay();
		LocalDateTime prdEndYmd = SoltechUtils.parseDateTime(strPrdEndYmd).toLocalDate().atStartOfDay();
		List<LocalDateTime> localDateTimeList = SoltechUtils.calcDateBetween(prdBgngYmd, prdEndYmd, containsHldy,
				holidaysSet);

		return AtrzLinkCommand.builder().docSeCd(docSeCd).drftrId(drftrId).docNo(docNo).atrzMapping(atrzMapping)
				.strPrdBgngYmd(strPrdBgngYmd).strPrdEndYmd(strPrdEndYmd).prdBgngYmd(prdBgngYmd).prdEndYmd(prdEndYmd)
				.containsHldy(containsHldy).holidaysSet(holidaysSet).betweenLocalDateTimeList(localDateTimeList)
				.build();
	}

	/***
	 * 결재 상태 수정 근태 연계
	 * 
	 * @param dto 결재 응답 DTO 클래스
	 * @throws Exception
	 */
	public void updtAtrzSttsLinkAtdc(AtrzResponse dto) throws Exception {
		if (ObjectUtils.isEmpty(dto)) {
			return;
		}

		if ("00020".equals(dto.getAtrzSttsSeCd())) {
			/*** (CD) 결재완료 */
			AtrzLinkCommand commandDTO = createAtrzLinkDTO(dto.getAtrzData(), dto.getDocSeCd(), dto.getDrftrId(),
					dto.getDocNo());
			atrzKafkaProducer.sendAtrzLinkAtdc(commandDTO);
		}
	}

	/***
	 * 결재 등록/수정 파일 연계
	 * 
	 * @param dtoList 파일 등록/수정 Command DTO 레코드 목록
	 * @throws Exception
	 */
	public void upsertAtrzLinkFile(List<FileUpsertCommand> dtoList) throws Exception {
		if (ObjectUtils.isEmpty(dtoList)) {
			return;
		}
		atrzKafkaProducer.sendAtrzLinkFile(dtoList);
	}

	/***
	 * 결재 상태 수정 일정 연계
	 * 
	 * @param dto 결재 응답 DTO 클래스
	 * @throws Exception
	 */
	public void updtAtrzSttsLinkSchdl(AtrzResponse dto) throws Exception {
		if (ObjectUtils.isEmpty(dto)) {
			return;
		}

		if ("00020".equals(dto.getAtrzSttsSeCd())) {
			/*** (CD) 결재완료 */
			AtrzLinkCommand commandDTO = createAtrzLinkDTO(dto.getAtrzData(), dto.getDocSeCd(), dto.getDrftrId(),
					dto.getDocNo());
			atrzKafkaProducer.sendAtrzLinkSchdl(commandDTO);
		}
	}

	/***
	 * 결재 등록/수정 휴가 연계
	 * 
	 * @param dto 결재 등록/수정 Command DTO 레코드
	 * @throws Exception
	 */
	public void upsertAtrzLinkVctn(AtrzUpsertCommand dto) throws Exception {
		if (ObjectUtils.isEmpty(dto)) {
			return;
		}
		atrzKafkaProducer
				.sendAtrzLinkVctn(createAtrzLinkDTO(dto.atrzData(), dto.docSeCd(), dto.drftrId(), dto.docNo()));
	}
}