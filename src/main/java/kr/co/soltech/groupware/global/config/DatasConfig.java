package kr.co.soltech.groupware.global.config;

import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.cache.Caching;
import javax.cache.spi.CachingProvider;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.cache.jcache.JCacheCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;
import org.springframework.lang.NonNull;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import lombok.extern.slf4j.Slf4j;

/***
 * 데이터 관련 설정 클래스
 */
@Slf4j
@EnableCaching
@EnableJpaAuditing
@EntityScan("kr.co.soltech.groupware")
@Configuration
public class DatasConfig {
	/***
	 * 데이터베이스 드라이버
	 */
	private final String datasourceDriver;

	/***
	 * 데이터베이스 URL
	 */
	private final String datasourceUrl;

	/***
	 * 데이터베이스 ID
	 */
	private final String datasourceUsername;

	/***
	 * 데이터베이스 패스워드
	 */
	private final String datasourcePassword;

	/***
	 * 데이터베이스 커넥션풀 최대 사이즈
	 */
	private final int maximumPoolSize;

	/***
	 * 페이지당 크기
	 */
	private final int PAGE_PER_SIZE = 20;

	/***
	 * 페이지당 크기
	 */
	private static final int STREAMING_PAGE_PER_SIZE = 100;

	/***
	 * 생성자
	 * 
	 * @param secretKey          : 데이터베이스 패스워드 암호화를 풀기 위한 KEY
	 * @param algorithm          : 데이터베이스 암호화하는데 선택된 알고리즘
	 * @param datasourceDriver   : 데이터베이스 드라이버
	 * @param datasourceUrl      : 데이터베이스 URL
	 * @param datasourceUsername : 데이터베이스 ID
	 * @param datasourcePassword : 데이터베이스 패스워드
	 * @param maximumPoolSize    : 데이터베이스 커넥션풀 최대 사이즈
	 * @param cacheConfig        : 캐시
	 */
	public DatasConfig(@Value("${soltech.groupware.secret.key:[SECRET_KEY]}") String secretKey,
			@Value("${soltech.groupware.secret.algorithm:AES}") String algorithm,
			@Value("${spring.datasource.driver-class-name}") String datasourceDriver,
			@Value("${spring.datasource.url}") String datasourceUrl,
			@Value("${spring.datasource.username}") String datasourceUsername,
			@Value("${spring.datasource.password}") String datasourcePassword,
			@Value("${spring.datasource.hikari.maximum-pool-size:10}") int maximumPoolSize,
			@Value("${spring.cache.jcache.config}") String cacheConfig) {
		this.datasourceDriver = datasourceDriver;
		this.datasourceUrl = datasourceUrl;
		this.datasourceUsername = datasourceUsername;
		try {
			if (!ObjectUtils.isEmpty(algorithm)) {
				datasourcePassword = SoltechUtils.decode(algorithm, secretKey, datasourcePassword);
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		} finally {
			this.datasourcePassword = datasourcePassword;
		}
		this.maximumPoolSize = maximumPoolSize;
	}

	/***
	 * 데이터베이스 연결
	 * 
	 * @return 데이터베이스에 연결된 데이터소스
	 * @throws Exception
	 */
	@Bean
	DataSource decodeDatasource() throws Exception {
		HikariConfig hikariConfig = new HikariConfig(); // DriverManagerDataSource();
		hikariConfig.setDriverClassName(datasourceDriver);
		hikariConfig.setJdbcUrl(datasourceUrl);
		hikariConfig.setUsername(datasourceUsername);
		hikariConfig.setPassword(datasourcePassword);
		hikariConfig.setMaximumPoolSize(maximumPoolSize);

		return new HikariDataSource(hikariConfig);
	}

	/***
	 * Query시 ehCache를 생성할 때 캐시의 key 생성(url관련)
	 * 
	 * @return 캐싱 key
	 */
	@Bean("urlCacheKeyGenerator")
	KeyGenerator urlCacheKeyGenerator() {
		return new KeyGenerator() {
			@Override
			public @NonNull String generate(@NonNull Object target, @NonNull Method method, @NonNull Object... params) {
				List<String> paramList = new ArrayList<String>();
				for (Object obj : params) {
					paramList.add((String) obj);
				}
				StringBuilder stringBuilder = new StringBuilder();
				for (String key : paramList) {
					stringBuilder.append(key.replace("/", "-")).append("-");
				}

				return stringBuilder.toString();
			}
		};
	}

	/***
	 * ObjectMapper 설정
	 * 
	 * @return
	 */
	@Bean
	ObjectMapper objectMapper() {
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

		return objectMapper;
	}

	/***
	 * Pageable 파라메터 자동 설정
	 */
	@Bean
	PageableHandlerMethodArgumentResolverCustomizer pageableCustomizer() {
		return resolver -> {
			resolver.setFallbackPageable(PageRequest.of(0, PAGE_PER_SIZE));
			resolver.setOneIndexedParameters(false);
		};
	}

	/***
	 * CacheManager 설정
	 * 
	 * @return
	 * @throws IOException
	 */
	@Primary
	@Bean(name = "cacheManager")
	CacheManager cacheManager(@Value("${spring.cache.jcache.config}") String cacheConfig, ResourceLoader resourceLoader)
			throws IOException {
		CachingProvider provider = Caching.getCachingProvider("org.ehcache.jsr107.EhcacheCachingProvider");
		Resource resource = resourceLoader.getResource(cacheConfig);
		javax.cache.CacheManager jCacheManager = provider.getCacheManager(resource.getURI(),
				getClass().getClassLoader());

		return new JCacheCacheManager(jCacheManager);
	}
}
