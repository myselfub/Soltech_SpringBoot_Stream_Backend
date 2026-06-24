package kr.co.soltech.groupware.atdc.interfaces;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atdc.domain.service.AtdcDomainService;
import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 근태 카푸카 컨슈머 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AtdcKafkaConsumer {
	/***
	 * 근태 도메인 서비스 클래스
	 */
	private final AtdcDomainService atdcDomainService;

	@KafkaListener(topics = "${groupware.kafka.atdc.jpa.upsert-by-atrz}", groupId = "${groupware.kafka.group.id}")
	public void listenUpsertAtdcByAtrz(AtrzLinkCommand dto, Acknowledgment acknowledgment) {
		try {
			log.info("Received Atdc Upsert By Atrz: {}", dto);
			atdcDomainService.updtAtdcByAtrz(dto);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("UpsertAtdcByAtrz Failed: {}", e.getMessage());
		}
	}
}