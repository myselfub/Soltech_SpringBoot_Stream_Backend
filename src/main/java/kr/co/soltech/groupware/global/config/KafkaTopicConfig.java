package kr.co.soltech.groupware.global.config;

import java.util.List;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@ConfigurationProperties(prefix = "groupware.kafka")
@Getter
@Setter
public class KafkaTopicConfig {
	private KafkaTopicProperties topic;

	@Getter
	@Setter
	public static class KafkaTopicProperties {
		private List<String> createNames;
	}

	@Bean
	KafkaAdmin.NewTopics createTopics() {
		if (topic == null || topic.getCreateNames() == null) {
			log.warn("createNames is Empty");
			return null;
		}
		/* 4시간 */
		long ttlMs = 4 * 60 * 60 * 1000;
		/* 100MB */
		long byteSize = 100 * 1024 * 1024;
		List<NewTopic> topics = topic.getCreateNames().stream().distinct()
				.map(name -> TopicBuilder.name(name).partitions(1).replicas(1)
						.config("retention.ms", String.valueOf(ttlMs))
						.config("retention.bytes", String.valueOf(byteSize)).build())
				.toList();

		return new KafkaAdmin.NewTopics(topics.toArray(new NewTopic[0]));
	}
}