package kr.co.soltech.groupware.vctn.domain.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.vctn.application.VctnMapper;
import kr.co.soltech.groupware.vctn.application.dto.VctnUpsertCommand;
import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import kr.co.soltech.groupware.vctn.domain.repository.VctnCommandRepository;
import lombok.RequiredArgsConstructor;

/***
 * 휴가 도메인 서비스 클래스
 */
@Service
@RequiredArgsConstructor
public class VctnDomainService {
	/***
	 * 휴가 Command 레포지토리 인터페이스
	 */
	private final VctnCommandRepository vctnCommandRepository;

	/***
	 * 휴가 매퍼 클래스
	 */
	private final VctnMapper vctnMapper;

	/***
	 * 휴가 엔티티 클래스 생성
	 * 
	 * @param vctnUserId  휴가 사용자 ID
	 * @param vctnSeCd    휴가 구분 코드
	 * @param vctnBgngYmd 휴가 시작 일자
	 * @param vctnEndYmd  휴가 종료 일자
	 * @param vctnUseCnts 휴가 사용 수
	 * @param atrzDocNo   결재 문서 번호
	 * @return 휴가 엔티티 클래스
	 */
	private VctnEntity createVctnEntity(String vctnUserId, String vctnSeCd, String vctnBgngYmd, String vctnEndYmd,
			BigDecimal vctnUseCnt, String atrzDocNo) throws Exception {
		VctnUpsertCommand commandDTO = VctnUpsertCommand.builder().vctnUserId(vctnUserId).vctnSeCd(vctnSeCd)
				.vctnBgngYmd(vctnBgngYmd).vctnEndYmd(vctnEndYmd).vctnUseCnt(vctnUseCnt).atrzDocNo(atrzDocNo).build();
		VctnEntity entity = vctnMapper.of(commandDTO);
		entity.preCommand();
		entity.prePersist();
		entity = entity.toBuilder().rgtrId("System").mdfrId("System").build();

		return entity;
	}

	/***
	 * 결재 등록/수정 휴가 연계
	 * 
	 * @param dto 결재 연계 Command DTO 레코드
	 * @throws Exception
	 */
	public void upsertVctnByAtrz(AtrzLinkCommand dto) throws Exception {
		String drftrId = dto.drftrId();
		String docNo = dto.docNo();

		Map<String, Object> mapping = dto.atrzMapping();

		/*** (CLSF) 휴가구분코드(cmmn_cd_id_1020) */
		String vctnSeCd = (String) mapping.get("vctn_se_cd");
		if (!ObjectUtils.isEmpty(vctnSeCd)) {
			return;
		}

		String strPrdBgngYmd = dto.strPrdBgngYmd();
		String strPrdEndYmd = dto.strPrdEndYmd();

		boolean containsHldy = dto.containsHldy();
		Set<LocalDate> holidaysSet = dto.holidaysSet();

		List<LocalDateTime> localDateTimeList = dto.betweenLocalDateTimeList();
		double prdDay = dto.getPrdDay();

		List<VctnEntity> vctnEntityList = new ArrayList<VctnEntity>();
		if (prdDay > 1d) {
			LocalDateTime startLocalDateTime = null;
			LocalDateTime preLocalDateTime = null;
			for (int idx = 0; idx < localDateTimeList.size(); idx++) {
				LocalDateTime localDateTime = localDateTimeList.get(idx);
				if (ObjectUtils.isEmpty(startLocalDateTime)) {
					startLocalDateTime = localDateTime;
				}
				if (!ObjectUtils.isEmpty(preLocalDateTime)
						&& Duration.between(preLocalDateTime, localDateTime).toDays() > 1) {
					BigDecimal vctnUseCnts = BigDecimal.valueOf(
							-1 * SoltechUtils.calcDateDiff(preLocalDateTime, localDateTime, containsHldy, holidaysSet));
					if (startLocalDateTime != null && !ObjectUtils.isEmpty(startLocalDateTime)) {
						strPrdBgngYmd = startLocalDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
					}
					if (preLocalDateTime != null && !ObjectUtils.isEmpty(preLocalDateTime)) {
						strPrdEndYmd = preLocalDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
					}
					VctnEntity entity = createVctnEntity(drftrId, vctnSeCd, strPrdBgngYmd, strPrdEndYmd, vctnUseCnts,
							docNo);
					vctnEntityList.add(entity);
					startLocalDateTime = null;
				}
				preLocalDateTime = localDateTime;
				if (idx == localDateTimeList.size() - 1) {
					BigDecimal vctnUseCnts = BigDecimal.valueOf(
							-1 * SoltechUtils.calcDateDiff(preLocalDateTime, localDateTime, containsHldy, holidaysSet));
					if (startLocalDateTime != null && !ObjectUtils.isEmpty(startLocalDateTime)) {
						strPrdBgngYmd = startLocalDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
					}
					if (preLocalDateTime != null && !ObjectUtils.isEmpty(preLocalDateTime)) {
						strPrdEndYmd = preLocalDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
					}
					VctnEntity entity = createVctnEntity(drftrId, vctnSeCd, strPrdBgngYmd, strPrdEndYmd, vctnUseCnts,
							docNo);
					vctnEntityList.add(entity);
					startLocalDateTime = null;
				}
			}
		} else {
			BigDecimal vctnUseCnts = BigDecimal.valueOf(-1d * prdDay);
			if (vctnSeCd.startsWith("0002")) {
				/*** (CD) 반차 */
				vctnUseCnts = BigDecimal.valueOf(-1 * 0.5d);
			}
			VctnEntity entity = createVctnEntity(drftrId, vctnSeCd, strPrdBgngYmd, strPrdEndYmd, vctnUseCnts, docNo);
			vctnEntityList.add(entity);
		}
		vctnCommandRepository.upsertAllVctn(vctnEntityList);
	}
}