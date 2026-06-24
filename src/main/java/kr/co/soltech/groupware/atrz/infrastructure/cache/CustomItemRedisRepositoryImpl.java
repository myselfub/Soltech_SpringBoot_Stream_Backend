package kr.co.soltech.groupware.atrz.infrastructure.cache;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.redis.core.RedisKeyValueTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomItemRedisRepositoryImpl implements CustomItemRedisRepository {
	/*
	private final RedisTemplate<String, Object> redisTemplate;
	private final RedisKeyValueTemplate redisKeyValueTemplate;
	@SuppressWarnings("unused")
	private final ObjectMapper objectMapper;
	private final int FETCH_LIMIT = DatasConfig.getStreamingPagePerSize();

	@Override
	public Optional<ItemRedisEntity> findByIdItem(ItemId id) throws Exception {
		return redisKeyValueTemplate.findById(ItemRedisEntity.from(ItemEntity.builder().id(id).build()).getId(),
				ItemRedisEntity.class);
	}

	@Override
	public List<ItemRedisEntity> findAllByDivCd(String divCd) throws Exception {
		Set<Object> keySet = redisTemplate.opsForZSet().range(ItemRedisEntity.getIndexKey(), 0, -1);
		List<ItemRedisEntity> resultList = new ArrayList<>();
		for (Object keyObj : keySet) {
			if (ObjectUtils.isEmpty(keyObj)) {
				continue;
			}
			String keyStr = (String) keyObj;
			String parsedDivCd = ItemRedisEntity.builder().id(keyStr).build().parseId().getDivCd();
			if (!divCd.equals(parsedDivCd)) {
				continue;
			}
			ItemRedisEntity redisEntity = redisKeyValueTemplate.findById((String) keyStr, ItemRedisEntity.class)
					.orElse(ItemRedisEntity.builder().id(keyStr).empty(true).build());
			resultList.add(redisEntity);
		}

		return resultList;
	}

	@Override
	public long getCount(ItemDto.SearchConditionItem searchCondition) throws Exception {
		if (!ObjectUtils.isEmpty(searchCondition.getDivCd())) {
			Set<Object> keySet = redisTemplate.opsForZSet().range(ItemRedisEntity.getIndexKey(), 0, -1);
			return keySet.stream().filter(Objects::nonNull).filter(keyObj -> {
				ItemId id = ItemRedisEntity.builder().id((String) keyObj).build().parseId();
				boolean filter = searchCondition.getDivCd().equals(id.getDivCd());
				if (!ObjectUtils.isEmpty(searchCondition.getStart())
						&& !ObjectUtils.isEmpty(searchCondition.getEnd())) {
					long start = Long.parseLong(searchCondition.getStart());
					long end = Long.parseLong(searchCondition.getEnd());
					long ymdhh = Long.parseLong(id.getYmdhh());
					filter = ymdhh >= start && ymdhh <= end;
				}
				return filter;
			}).count();
		}
		if (!ObjectUtils.isEmpty(searchCondition.getStart()) && !ObjectUtils.isEmpty(searchCondition.getEnd())) {
			long min = Long.parseLong(searchCondition.getStart());
			long max = Long.parseLong(searchCondition.getEnd());
			Long count = redisTemplate.opsForZSet().count(ItemRedisEntity.getIndexKey(), min, max);
			if (!ObjectUtils.isEmpty(count) && count > 0) {
				return count.longValue();
			}
		}

		return 0L;
	}

	@Override
	public void saveItem(ItemRedisEntity redisEntity) throws Exception {
		redisKeyValueTemplate.update(redisEntity);
		String ymdhh = redisEntity.parseId().getYmdhh();
		long score = Long.parseLong(ymdhh);
		// redisTemplate.opsForValue().set(redisEntity.getId(), redisEntity,
		// Duration.ofSeconds(3600L));

		redisTemplate.opsForZSet().add(ItemRedisEntity.getIndexKey(), redisEntity.getId(), (double) score);
	}

	public void deleteByIdItem(ItemId id) throws Exception {
		redisKeyValueTemplate.delete(ItemRedisEntity.from(id).getId(), ItemRedisEntity.class);
	}

	@Override
	public Page<ItemRedisEntity> findPeriodPage(Pageable pageable, ItemDto.SearchConditionItem searchCondition)
			throws Exception {
		long min = Long.parseLong(searchCondition.getStart());
		long max = Long.parseLong(searchCondition.getEnd());

		Set<Object> keySet = redisTemplate.opsForZSet().rangeByScore(ItemRedisEntity.getIndexKey(), min, max,
				pageable.getOffset(), pageable.getPageSize());

		if (ObjectUtils.isEmpty(keySet)) {
			return new PageImpl<ItemRedisEntity>(List.of(), pageable, 0);
		}

		Long total = redisTemplate.opsForZSet().count(ItemRedisEntity.getIndexKey(), min, max);

		List<ItemRedisEntity> resultList = keySet.stream().map(String::valueOf)
				.map(key -> redisKeyValueTemplate.findById(key, ItemRedisEntity.class).orElse(null))
				.filter(Objects::nonNull).toList();

		return new PageImpl<ItemRedisEntity>(resultList, pageable, total != null ? total : 0);
	}

	@Override
	public List<ItemRedisEntity> findPeriodList(ItemDto.SearchConditionItem searchCondition) throws Exception {
		long min = Long.parseLong(searchCondition.getStart());
		long max = Long.parseLong(searchCondition.getEnd());

		Set<Object> keySet = redisTemplate.opsForZSet().rangeByScore(ItemRedisEntity.getIndexKey(), min, max);

		if (ObjectUtils.isEmpty(keySet)) {
			return List.of();
		}

		//List<String> keyList = keySet.stream().map(String::valueOf).toList();
		//List<Object> redisResultList = redisTemplate.opsForValue().multiGet(keyList);

		//return redisResultList.stream().filter(Objects::nonNull)
		//		.map(redisResult -> objectMapper.convertValue(redisResult, ItemRedisEntity.class))
		//		.collect(Collectors.toList());

		return keySet.stream().map(String::valueOf)
				.map(key -> redisKeyValueTemplate.findById(key, ItemRedisEntity.class).orElse(null))
				.filter(Objects::nonNull).toList();
	}

	@Override
	public Stream<ItemRedisEntity> findPeriodStream(ItemDto.SearchConditionItem searchCondition) throws Exception {
		long min = Long.parseLong(searchCondition.getStart());
		long max = Long.parseLong(searchCondition.getEnd());

		Iterable<ItemRedisEntity> iterable = () -> new Iterator<>() {
			int offset = 0;
			Queue<ItemRedisEntity> buffer = new LinkedList<>();
			boolean hasMore = true;

			@Override
			public boolean hasNext() {
				if (buffer.isEmpty() && hasMore) {
					fetchNextBatch();
				}
				return !buffer.isEmpty();
			}

			@Override
			public ItemRedisEntity next() {
				return buffer.poll();
			}

			private void fetchNextBatch() {
				Set<Object> keySet = redisTemplate.opsForZSet().rangeByScore(ItemRedisEntity.getIndexKey(), min, max,
						offset, FETCH_LIMIT);

				if (ObjectUtils.isEmpty(keySet)) {
					hasMore = false;
					return;
				}

				for (Object keyObj : keySet) {
					String key = String.valueOf(keyObj);
					Optional<ItemRedisEntity> entity = redisKeyValueTemplate.findById(key, ItemRedisEntity.class);

					if (entity.isPresent()) {
						buffer.add(entity.get());
					} else {
						redisTemplate.opsForZSet().remove(ItemRedisEntity.getIndexKey(), key);
					}
				}

				//keySet.stream().map(String::valueOf)
				//		.map(key -> redisKeyValueTemplate.findById(key, ItemRedisEntity.class).orElse(null))
				//		.filter(Objects::nonNull).forEach(buffer::add);

				offset += FETCH_LIMIT;
				if (keySet.size() < FETCH_LIMIT) {
					hasMore = false;
				}
			}
		};

		return StreamSupport.stream(iterable.spliterator(), false);
	}
	*/
}