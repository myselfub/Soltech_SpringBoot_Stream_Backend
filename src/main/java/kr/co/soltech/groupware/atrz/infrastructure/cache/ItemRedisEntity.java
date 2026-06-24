package kr.co.soltech.groupware.atrz.infrastructure.cache;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@ToString
@Builder(toBuilder = true)
//@RedisHash(value = "item", timeToLive = 3600)
public class ItemRedisEntity {
	/*
	@Id
	private String id;

	private BigDecimal val1;

	private BigDecimal val2;

	private String val3;

	@JsonIgnore
	private transient boolean empty;

	private static final String KEY_PREFIX = "item";

	private static final String DELIMITER = ":";

	private static final String INDEX_KEY = "index:ymdhh";

	private static final String CACHE_KEY_PREFIX = "period";

	private static final String PHANTOM = "phantom";

	private static String createId(String ymdhh, String divCd) {
		return ymdhh + DELIMITER + divCd;
	}

	public static String getKeyPrefix() {
		return KEY_PREFIX;
	}

	public static String getIndexKey() {
		return KEY_PREFIX + DELIMITER + INDEX_KEY;
	}

	public static String getCacheKeyPrefix() {
		return KEY_PREFIX + DELIMITER + CACHE_KEY_PREFIX + DELIMITER;
	}

	public static String getPhantom() {
		return DELIMITER + PHANTOM;
	}

	public static String removeKeyPrefix(String key) {
		return key.substring((KEY_PREFIX + DELIMITER).length());
	}

	public ItemId parseId() {
		if (ObjectUtils.isEmpty(this.id)) {
			return null;
		}

		String[] parsedId = this.id.split(DELIMITER);

		if (parsedId.length < 2) {
			throw new IllegalArgumentException("Invalid ID components");
		}

		// ymdhh, divCd
		return new ItemId(parsedId[0], parsedId[1]);
	}

	public ItemEntity toEntity() {
		return ItemEntity.builder().id(this.parseId()).val1(this.val1).val2(this.val2).val3(this.val3).build();
	}

	public static ItemRedisEntity from(ItemEntity entity) {
		return ItemRedisEntity.builder().id(createId(entity.getId().getYmdhh(), entity.getId().getDivCd()))
				.val1(entity.getVal1()).val2(entity.getVal2()).val3(entity.getVal3()).build();
	}

	public static ItemRedisEntity from(ItemId id) {
		return ItemRedisEntity.builder().id(createId(id.getYmdhh(), id.getDivCd())).build();
	}
	*/
}