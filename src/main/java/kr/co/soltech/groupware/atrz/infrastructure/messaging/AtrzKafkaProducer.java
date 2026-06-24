package kr.co.soltech.groupware.atrz.infrastructure.messaging;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import kr.co.soltech.groupware.atrz.application.dto.AtrzLinkCommand;
import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 카푸카 프로듀서 클래스
 */
@Slf4j
@Service
public class AtrzKafkaProducer {
	private final KafkaTemplate<String, String> kafkaTemplate;
	private final KafkaTemplate<String, AtrzLinkCommand> kafkaTemplateAtrzLinkCommand;
	private final KafkaTemplate<String, List<FileUpsertCommand>> kafkaTemplateAtrzLinkFile;
	private final String ATRZ_LINK_ATDC_TOPIC_NAME;
	private final String ATRZ_LINK_FILE_TOPIC_NAME;
	private final String ATRZ_LINK_SCHDL_TOPIC_NAME;
	private final String ATRZ_LINK_VCTN_TOPIC_NAME;

	public AtrzKafkaProducer(KafkaTemplate<String, String> kafkaTemplate,
			KafkaTemplate<String, List<FileUpsertCommand>> kafkaTemplateAtrzLinkFile,
			KafkaTemplate<String, AtrzLinkCommand> kafkaTemplateAtrzLinkCommand,
			@Value("${groupware.kafka.atdc.jpa.upsert-by-atrz}") String atrzLinkAtdcTopicName,
			@Value("${groupware.kafka.file.jpa.upsert-all-by-atrz}") String atrzLinkFileTopicName,
			@Value("${groupware.kafka.schdl.jpa.upsert-by-atrz}") String atrzLinkSchdlTopicName,
			@Value("${groupware.kafka.vctn.jpa.upsert-by-atrz}") String atrzLinkVctnTopicName) {
		this.kafkaTemplate = kafkaTemplate;
		this.kafkaTemplateAtrzLinkFile = kafkaTemplateAtrzLinkFile;
		this.kafkaTemplateAtrzLinkCommand = kafkaTemplateAtrzLinkCommand;
		this.ATRZ_LINK_ATDC_TOPIC_NAME = atrzLinkAtdcTopicName;
		this.ATRZ_LINK_FILE_TOPIC_NAME = atrzLinkFileTopicName;
		this.ATRZ_LINK_SCHDL_TOPIC_NAME = atrzLinkSchdlTopicName;
		this.ATRZ_LINK_VCTN_TOPIC_NAME = atrzLinkVctnTopicName;
	}

	public void sendMessage(String topic, String message) {
		CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, message);

		future.whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("Sent message offset: " + result.getRecordMetadata().offset());
			} else {
				log.error("Unable to send message: {}", ex.getMessage());
			}
		});
	}

	/***
	 * 결재 등록/수정 근태 연계
	 * 
	 * @param dto 결재 연계 Command DTO 레코드
	 */
	public void sendAtrzLinkAtdc(AtrzLinkCommand dto) {
		CompletableFuture<SendResult<String, AtrzLinkCommand>> future = kafkaTemplateAtrzLinkCommand
				.send(ATRZ_LINK_ATDC_TOPIC_NAME, dto);
		future.whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("AtrzLinkAtdc, offset: {}", result.getRecordMetadata().offset());
			} else {
				log.error("AtrzLinkAtdc Error: {}", ex.getMessage());
			}
		});
	}

	/***
	 * 결재 등록/수정 파일 연계
	 * 
	 * @param dtoList 파일 등록/수정 Command DTO 레코드 목록
	 */
	public void sendAtrzLinkFile(List<FileUpsertCommand> dtoList) {
		CompletableFuture<SendResult<String, List<FileUpsertCommand>>> future = kafkaTemplateAtrzLinkFile
				.send(ATRZ_LINK_FILE_TOPIC_NAME, dtoList);
		future.whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("AtrzLinkFile, offset: {}", result.getRecordMetadata().offset());
			} else {
				log.error("AtrzLinkFile Error: {}", ex.getMessage());
			}
		});
	}

	/***
	 * 결재 등록/수정 일정 연계
	 * 
	 * @param dto 결재 연계 Command DTO 레코드
	 */
	public void sendAtrzLinkSchdl(AtrzLinkCommand dto) {
		CompletableFuture<SendResult<String, AtrzLinkCommand>> future = kafkaTemplateAtrzLinkCommand
				.send(ATRZ_LINK_SCHDL_TOPIC_NAME, dto);
		future.whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("AtrzLinkSchdl, offset: {}", result.getRecordMetadata().offset());
			} else {
				log.error("AtrzLinkSchdl Error: {}", ex.getMessage());
			}
		});
	}

	/***
	 * 결재 등록/수정 휴가 연계
	 * 
	 * @param dto 결재 연계 Command DTO 레코드
	 */
	public void sendAtrzLinkVctn(AtrzLinkCommand dto) {
		CompletableFuture<SendResult<String, AtrzLinkCommand>> future = kafkaTemplateAtrzLinkCommand
				.send(ATRZ_LINK_VCTN_TOPIC_NAME, dto);
		future.whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("AtrzLinkVctn, offset: {}", result.getRecordMetadata().offset());
			} else {
				log.error("AtrzLinkVctn Error: {}", ex.getMessage());
			}
		});
	}
}