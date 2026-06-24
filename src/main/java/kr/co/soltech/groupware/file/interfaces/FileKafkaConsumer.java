package kr.co.soltech.groupware.file.interfaces;

import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.file.application.dto.FileUpsertCommand;
import kr.co.soltech.groupware.file.application.service.FileCommandService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 파일 카푸카 컨슈머 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FileKafkaConsumer {
	/***
	 * 파일 어플리케이션 Command 서비스 클래스
	 */
	private final FileCommandService fileCommandService;

	@KafkaListener(topics = "${groupware.kafka.file.jpa.upsert-all-by-atrz}", groupId = "${groupware.kafka.group.id}")
	public void listenUpsertAllFile(List<FileUpsertCommand> dtoList, Acknowledgment acknowledgment) {
		try {
			log.info("Received FileUpsertCommand: {}", dtoList);
			fileCommandService.upsertAllFile(dtoList);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("Upsert All File Failed: {}", e.getMessage());
		}
	}
}