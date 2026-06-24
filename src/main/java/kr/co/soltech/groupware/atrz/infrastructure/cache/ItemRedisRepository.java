package kr.co.soltech.groupware.atrz.infrastructure.cache;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface ItemRedisRepository extends CrudRepository<ItemRedisEntity, String>, CustomItemRedisRepository {
}