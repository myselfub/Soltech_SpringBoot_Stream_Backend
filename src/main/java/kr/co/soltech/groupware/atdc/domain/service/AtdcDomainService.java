package kr.co.soltech.groupware.atdc.domain.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.atdc.application.AtdcMapper;
import kr.co.soltech.groupware.atdc.application.dto.AtdcUpsertCommand;
import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import kr.co.soltech.groupware.atdc.domain.repository.AtdcCommandRepository;
import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import lombok.RequiredArgsConstructor;

/***
 * 근태 도메인 서비스 클래스
 */
@Service
@RequiredArgsConstructor
public class AtdcDomainService {
	/***
	 * 근태 Command 레포지토리 인터페이스
	 */
	private final AtdcCommandRepository atdcCommandRepository;

	/***
	 * 근태 매퍼 클래스
	 */
	private final AtdcMapper atdcMapper;

	/***
	 * 근태 엔티티 클래스 생성
	 * 
	 * @param atdcUserId 근태 사용자 ID
	 * @param atdcYmd    근태 일자
	 * @param atdcTm     근태 시각
	 * @param atdcSeCd   근태 구분 코드
	 * @return 근태 엔티티 클래스
	 */
	private AtdcEntity createAtdcEntity(String atdcUserId, String atdcYmd, String atdcTm, String atdcSeCd)
			throws Exception {
		AtdcUpsertCommand commandDTO = AtdcUpsertCommand.builder().atdcUserId(atdcUserId).atdcYmd(atdcYmd)
				.atdcTm(atdcTm).atdcSeCd(atdcSeCd).build();
		AtdcEntity entity = atdcMapper.of(commandDTO);
		entity.preCommand();
		entity.prePersist();
		entity = entity.toBuilder().rgtrId("System").mdfrId("System").build();

		return entity;
	}

	/***
	 * 결재 등록/수정 근태 연계
	 * 
	 * @param dto 결재 연계 Command DTO 레코드
	 * @throws Exception
	 */
	public void updtAtdcByAtrz(AtrzLinkCommand dto) throws Exception {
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

		LocalDateTime prdBgngYmd = dto.prdBgngYmd();

		List<LocalDateTime> localDateTimeList = dto.betweenLocalDateTimeList();
		double prdDay = dto.getPrdDay();

		List<AtdcEntity> entityList = new ArrayList<AtdcEntity>();
		if ((int) prdDay > 1) {
			LocalDateTime startLocalDateTime = null;
			for (int idx = 0; idx < localDateTimeList.size(); idx++) {
				LocalDateTime localDateTime = localDateTimeList.get(idx);
				if (ObjectUtils.isEmpty(startLocalDateTime)) {
					startLocalDateTime = localDateTime;
				}

				if (!ObjectUtils.isEmpty(atdcSeCd)) {
					String atdcTm = "0900";
					entityList.add(createAtdcEntity(drftrId,
							localDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd")), atdcTm, atdcSeCd));
				}
			}
		} else {
			if (!ObjectUtils.isEmpty(atdcSeCd)) {
				String atdcTm = "0900";
				if ("00022".equals(vctnSeCd)) {
					/*** (CD) 오후 반차 */
					atdcTm = "1400";
				}
				entityList.add(createAtdcEntity(drftrId, prdBgngYmd.format(DateTimeFormatter.ofPattern("yyyyMMdd")),
						atdcTm, atdcSeCd));
			}
		}
		atdcCommandRepository.upsertAllAtdc(entityList);
	}
}