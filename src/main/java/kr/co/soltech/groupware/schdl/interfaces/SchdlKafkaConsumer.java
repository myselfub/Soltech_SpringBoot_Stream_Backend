package kr.co.soltech.groupware.schdl.interfaces;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.schdl.domain.service.SchdlDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 일정 카푸카 컨슈머 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SchdlKafkaConsumer {
	/***
	 * 일정 도메인 서비스 클래스
	 */
	private final SchdlDomainService schdlDomainService;

	@KafkaListener(topics = "${groupware.kafka.schdl.jpa.upsert-by-atrz}", groupId = "${groupware.kafka.group.id}")
	public void listenUpsertSchdlByAtrz(AtrzLinkCommand dto, Acknowledgment acknowledgment) {
		try {
			log.info("Received Schdl Upsert By Atrz: {}", dto);
			schdlDomainService.updtSchdlByAtrz(dto);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("UpsertSchdlByAtrz Failed: {}", e.getMessage());
		}
	}
}