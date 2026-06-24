package kr.co.soltech.groupware.schdl.domain.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.global.model.YesNoTypeEnum;
import kr.co.soltech.groupware.schdl.application.SchdlMapper;
import kr.co.soltech.groupware.schdl.application.dto.SchdlUpsertCommand;
import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;
import kr.co.soltech.groupware.schdl.domain.repository.SchdlCommandRepository;
import lombok.RequiredArgsConstructor;

/***
 * 일정 도메인 서비스 클래스
 */
@Service
@RequiredArgsConstructor
public class SchdlDomainService {
	/***
	 * 일정 Command 레포지토리 인터페이스
	 */
	private final SchdlCommandRepository schdlCommandRepository;

	/***
	 * 일정 매퍼 클래스
	 */
	private final SchdlMapper schdlMapper;

	/***
	 * 일정 엔티티 클래스 생성
	 * 
	 * @param schdlId
	 * @param schdlUserId
	 * @param schdlSeCd
	 * @param schdlTtl
	 * @param schdlCn
	 * @param schdlBgngDt
	 * @param schdlEndDt
	 * @return 일정 엔티티 클래스
	 * @throws Exception
	 */
	private SchdlEntity createSchdlEntity(String schdlId, String schdlUserId, String schdlSeCd, String schdlTtl,
			String schdlCn, String schdlBgngDt, String schdlEndDt) throws Exception {
		// TODO: TTL 어떻게 가져올지 확인
		SchdlUpsertCommand commandDTO = SchdlUpsertCommand.builder().schdlId(schdlId).schdlUserId(schdlUserId)
				.schdlSeCd(schdlSeCd).schdlTtl(schdlTtl).schdlCn(schdlCn).schdlBgngDt(schdlBgngDt)
				.schdlEndDt(schdlEndDt).schdlRlsYn(YesNoTypeEnum.Y).build();
		commandDTO = commandDTO.prepareId();
		SchdlEntity entity = schdlMapper.of(commandDTO);
		entity.prePersist();

		return entity;
	}

	/***
	 * 제목 생성
	 * 
	 * @param prefix
	 * @param ttl
	 * @return
	 */
	private String createTtl(String prefix, String ttl) {
		if (ObjectUtils.isEmpty(prefix)) {
			return ttl;
		}

		return "[" + prefix + "]" + ttl;
	}

	/***
	 * 결재 휴가 연계 등록/수정
	 * 
	 * @param prdInfo
	 * @param docSeCd
	 * @param drftrId
	 * @param docNo
	 * @throws Exception
	 */
	public void updtSchdlByAtrz(AtrzLinkCommand dto) throws Exception {
		String drftrId = dto.drftrId();

		Map<String, Object> mapping = dto.atrzMapping();

		/*** (CLSF) 휴가구분코드(cmmn_cd_id_1020) */
		String vctnSeCd = (String) mapping.get("vctn_se_cd");
		if (!ObjectUtils.isEmpty(vctnSeCd)) {
			return;
		}

		/*** (CLSF) 근태구분코드(cmmn_cd_id_1010) */
		String atdcSeCd = (String) mapping.get("atdc_se_cd");
		if (!ObjectUtils.isEmpty(atdcSeCd)) {
			return;
		}

		/*** (CLSF) 일정구분코드(cmmn_cd_id_1030) */
		String schdlSeCd = (String) mapping.get("schdl_se_cd");
		if (!ObjectUtils.isEmpty(schdlSeCd)) {
			return;
		}
		/*** (CLSF) 일정구분명(cmmn_cd_nm_1030) */
		String schdlSeNm = (String) mapping.get("schdl_se_nm");
		if (!ObjectUtils.isEmpty(schdlSeNm)) {
			return;
		}

		String strPrdBgngYmd = dto.strPrdBgngYmd();
		String strPrdEndYmd = dto.strPrdEndYmd();
		LocalDateTime prdBgngYmd = dto.prdBgngYmd();
		LocalDateTime prdEndYmd = dto.prdEndYmd();

		List<LocalDateTime> localDateTimeList = dto.betweenLocalDateTimeList();
		double prdDay = dto.getPrdDay();

		List<SchdlEntity> schdlModelList = new ArrayList<SchdlEntity>();
		if ((int) prdDay > 1) {
			LocalDateTime startLocalDateTime = null;
			LocalDateTime preLocalDateTime = null;
			for (int idx = 0; idx < localDateTimeList.size(); idx++) {
				LocalDateTime localDateTime = localDateTimeList.get(idx);
				if (ObjectUtils.isEmpty(startLocalDateTime)) {
					startLocalDateTime = localDateTime;
				}

				if (!ObjectUtils.isEmpty(preLocalDateTime)
						&& Duration.between(preLocalDateTime, localDateTime).toDays() > 1) {
					if (!ObjectUtils.isEmpty(schdlSeCd)) {
						String strStartDate = SoltechUtils.dateTimeToString(startLocalDateTime, "yyyy-MM-dd HH:mm:ss");
						String strPreDate = SoltechUtils.dateTimeToString(preLocalDateTime, "yyyy-MM-dd HH:mm:ss");
						schdlModelList.add(createSchdlEntity("0", drftrId, schdlSeCd, createTtl(schdlSeNm, ""),
								schdlSeNm, strStartDate, strPreDate));
					}
					startLocalDateTime = null;
				}
				preLocalDateTime = localDateTime;
				if (idx == localDateTimeList.size() - 1) {
					if (!ObjectUtils.isEmpty(schdlSeCd)) {
						String strStartDate = SoltechUtils.dateTimeToString(startLocalDateTime, "yyyy-MM-dd HH:mm:ss");
						String strPreDate = SoltechUtils.dateTimeToString(preLocalDateTime, "yyyy-MM-dd HH:mm:ss");
						schdlModelList.add(createSchdlEntity("0", drftrId, schdlSeCd, createTtl(schdlSeNm, ""),
								schdlSeNm, strStartDate, strPreDate));
					}
					startLocalDateTime = null;
				}
			}
		} else {
			if (!ObjectUtils.isEmpty(schdlSeCd)) {
				if ("00021".equals(vctnSeCd)) {
					/*** (CD) 오전 반차 */
					prdBgngYmd = prdBgngYmd.withHour(9);
					prdEndYmd = prdEndYmd.withHour(14);
				} else if ("00022".equals(vctnSeCd)) {
					/*** (CD) 오후 반차 */
					prdBgngYmd = prdBgngYmd.withHour(14);
					prdEndYmd = prdEndYmd.withHour(18);
				}
				schdlModelList.add(createSchdlEntity(SoltechUtils.createEncodeId(), drftrId, schdlSeCd,
						createTtl(schdlSeNm, ""), schdlSeNm, strPrdBgngYmd, strPrdEndYmd));
			}
		}
		schdlCommandRepository.upsertAllSchdl(schdlModelList);
	}
}