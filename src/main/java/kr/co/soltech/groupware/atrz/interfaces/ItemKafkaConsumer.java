package kr.co.soltech.groupware.atrz.interfaces;

import java.util.Map;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class ItemKafkaConsumer {
	/*
	private final ItemJpaRepository itemJpaRepository;
	private final ItemRedisRepository itemRedisRepository;

	@KafkaListener(topics = "test-topic", groupId = "${sample.kafka.group.id}")
	public void listen(String message, Acknowledgment acknowledgment) {
		try {
			// TODO:
			System.out.println("Received Message: " + message);
			bizLogic(message);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			System.err.println("Commit Failed" + e.getMessage());
		}
	}

	private void bizLogic(String message) {
		// TODO:
		System.out.println("BizLogic " + message);
	}

	@KafkaListener(topics = "${sample.kafka.item.redis.exist}", groupId = "${sample.kafka.group.id}")
	public void listenRedisExistItem(ItemId id, Acknowledgment acknowledgment) {
		try {
			log.info("Received Redis Exist ItemId: {}", id);
			itemJpaRepository.findById(id).ifPresent(entity -> {
				log.info("Find Entity: {}", entity);
				itemRedisRepository.save(ItemRedisEntity.from(entity));
			});
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("Save Redis Entity Failed: {}", e.getMessage());
		}
	}

	@KafkaListener(topics = "${sample.kafka.item.redis.save}", groupId = "${sample.kafka.group.id}")
	public void listenRedisSaveItem(Map<String, String> map, Acknowledgment acknowledgment) {
		try {
			log.info("Received Redis Save map: {}", map);
			String start = map.getOrDefault("start", "");
			String end = map.getOrDefault("end", "");
			ItemDto.SearchConditionItem searchCondition = ItemDto.SearchConditionItem.builder().start(start).end(end).build();
			itemJpaRepository.findPeriodList(searchCondition).stream().forEach(entity -> {
				log.info("Find Entity: {}", entity);
				try {
					itemRedisRepository.saveItem(ItemRedisEntity.from(entity));
				} catch (Exception ex) {
					log.error("Save Redis Entity Foreach Failed: {}", ex.getMessage());
				}
			});
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("Save Redis Entity Failed: {}", e.getMessage());
		}
	}

	@KafkaListener(topics = "${sample.kafka.item.jpa.save}", groupId = "${sample.kafka.group.id}")
	public void listenJpaSaveItem(ItemEntity entity, Acknowledgment acknowledgment) {
		try {
			log.info("Received Jpa Save Entity: {}", entity);
			itemJpaRepository.save(entity);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("Save Jpa Entity Failed: {}", e.getMessage());
		}
	}

	@KafkaListener(topics = "${sample.kafka.item.jpa.delete}", groupId = "${sample.kafka.group.id}")
	public void listenJpaDeleteItem(ItemEntity entity, Acknowledgment acknowledgment) {
		try {
			log.info("Received Jpa Delete Entity: {}", entity);
			itemJpaRepository.delete(entity);
			acknowledgment.acknowledge();
		} catch (Exception e) {
			log.error("Delete Jpa Entity Failed: {}", e.getMessage());
		}
	}
	*/
}