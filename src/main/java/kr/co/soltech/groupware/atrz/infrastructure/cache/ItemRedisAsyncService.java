package kr.co.soltech.groupware.atrz.infrastructure.cache;

import java.util.concurrent.TimeUnit;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemRedisAsyncService {
	/*
	@SuppressWarnings("unused")
	private final ItemJpaRepository itemJpaRepository;
	private final ItemRedisRepository itemRedisRepository;
	private final RedissonClient redissonClient;

	public String createSaveItemCacheKey(ItemDto.SearchConditionItem searchCondition, int page) {
		return searchCondition.getStart() + ":" + searchCondition.getEnd() + ":" + page;
	}

	public String createSaveItemCacheKey(ItemDto.SearchConditionItem searchCondition) {
		return "divCd:" + searchCondition.getDivCd();
	}

	@Async("redisAsyncThreadPool")
	public void reidsSaveItemWithLock(String cacheKey, Iterable<ItemEntity> entityList) {
		String lockKey = "lock:" + ItemRedisEntity.getCacheKeyPrefix() + cacheKey;
		RLock rlock = redissonClient.getLock(lockKey);

		try {
			boolean isLocked = rlock.tryLock(0L, 10L, TimeUnit.SECONDS);

			if (isLocked) {
				entityList.forEach(entity -> {
					try {
						itemRedisRepository.saveItem(ItemRedisEntity.from(entity));
					} catch (Exception ex) {
						log.error("Save Redis Entity Async Foreach Failed: {}", ex.getMessage());
					}
				});
			}
		} catch (Exception e) {
			Thread.currentThread().interrupt();
			log.error("Save Redis Entity Async Failed: {}", e.getMessage());
		} finally {
			if (rlock.isHeldByCurrentThread()) {
				rlock.unlock();
			}
		}
	}
	*/
}