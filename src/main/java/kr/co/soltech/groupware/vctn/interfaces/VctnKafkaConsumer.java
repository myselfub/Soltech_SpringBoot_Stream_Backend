package kr.co.soltech.groupware.vctn.interfaces;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.vctn.domain.service.VctnDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴가 카푸카 컨슈머 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class VctnKafkaConsumer {
	/***
	 * 휴가 도메인 서비스 클래스
	 */
	private final VctnDomainService vctnDomainService;

	@KafkaListener(topics = "${groupware.kafka.vctn.jpa.upsert-by-atrz}", groupId = "${groupware.kafka.group.id}")
	public void listenUpsertVctnByAtrz(AtrzLinkCommand dto, Acknowledgment acknowledgment) {
		try {
			log.info("Received Vctn Upsert By Atrz: {}", dto);
			vctnDomainService.upsertVctnByAtrz(dto);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("UpsertVctnByAtrz Failed: {}", e.getMessage());
		}
	}
}