/**
Spring Boot 환경에서 DDD(Domain Driven Design)와 CQRS(Command Query Responsibility Segregation)를 적용하면
코드의 양은 늘어나지만, 각 객체의 책임이 명확해지고 유지보수성이 비약적으로 향상됩니다.
1️⃣ domain (비즈니스 핵심)

여기는 “비즈니스 규칙”만 존재
Spring 의존 최소화

item
 └─ domain
      ├─ Item.java                    // Aggregate Root (Entity)
      ├─ ItemStatus.java              // Enum
      ├─ ItemPrice.java               // Value Object
      ├─ ItemRepository.java          // Repository 인터페이스
      ├─ ItemDomainService.java       // 도메인 서비스 (복잡한 로직)
      ├─ ItemCreatedEvent.java        // 도메인 이벤트
      └─ exception
           ├─ ItemNotFoundException.java
           ├─ InvalidItemStateException.java

예시
public class Item {

    private Long id;
    private String name;
    private ItemPrice price;
    private ItemStatus status;

    public void changePrice(ItemPrice newPrice) {
        if (status == ItemStatus.SOLD_OUT) {
            throw new InvalidItemStateException();
        }
        this.price = newPrice;
    }
}

2️⃣ application (유스케이스 계층)

트랜잭션 시작
도메인 조합
외부 포트 호출

item
 └─ application
      ├─ ItemCreateService.java
      ├─ ItemUpdateService.java
      ├─ ItemQueryService.java
      ├─ dto
      │    ├─ ItemCreateRequest.java
      │    ├─ ItemUpdateRequest.java
      │    ├─ ItemResponse.java
      │    └─ ItemSearchCondition.java
      └─ mapper
           └─ ItemMapper.java

예시
@Service
@RequiredArgsConstructor
@Transactional
public class ItemCreateService {

    private final ItemRepository itemRepository;

    public Long create(ItemCreateRequest request) {
        Item item = ItemMapper.toEntity(request);
        itemRepository.save(item);
        return item.getId();
    }
}

3️⃣ infrastructure (기술 구현체)

DB, Kafka, 외부 API 등

item
 └─ infrastructure
      ├─ persistence
      │    ├─ ItemJpaRepository.java         // Spring Data JPA
      │    ├─ ItemRepositoryImpl.java        // domain Repository 구현
      │    └─ ItemQueryRepository.java       // QueryDSL
      │
      ├─ kafka
      │    ├─ ItemEventProducer.java
      │    └─ ItemEventConsumer.java
      │
      └─ config
           └─ ItemKafkaConfig.java

구조 설명

ItemRepository (domain 인터페이스)

ItemRepositoryImpl (infrastructure 구현체)

예시:

@Repository
@RequiredArgsConstructor
public class ItemRepositoryImpl implements ItemRepository {

    private final ItemJpaRepository itemJpaRepository;

    @Override
    public Item save(Item item) {
        return itemJpaRepository.save(item);
    }
}

4️⃣ presentation (API Controller 계층)

HTTP 요청 처리
validation
response 반환

item
 └─ presentation
      ├─ ItemController.java
      └─ ItemAdminController.java

예시
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/items")
public class ItemController {

    private final ItemCreateService itemCreateService;
    private final ItemQueryService itemQueryService;

    @PostMapping
    public ResponseEntity<Long> create(
            @RequestBody @Valid ItemCreateRequest request) {
        return ResponseEntity.ok(itemCreateService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(itemQueryService.get(id));
    }
}

🔥 최종 정리 그림
presentation
    ↓
application
    ↓
domain
    ↑
infrastructure


domain은 infrastructure를 모름

application은 domain + repository 사용

infrastructure는 domain 구현

presentation은 application만 의존

🎯 실무에서 자주 추가되는 것들
domain에 추가될 수 있는 것

ItemPolicy

ItemValidator

ItemFactory

application에 추가될 수 있는 것

ItemFacade

ItemCommandService

ItemEventPublisher

infrastructure에 추가될 수 있는 것

RedisItemCacheRepository

ItemSearchElasticsearchRepository

presentation (controller)
application (use case / dto)
domain (entity / repository interface)
infrastructure (jpa 구현 / query 구현 / db 접근)


DDD + CQRS에서 Mapper의 of()를 어디서 호출하느냐는
👉 어떤 모델을 어떤 모델로 바꾸는지에 따라 결정됩니다.

1️⃣ Request → Command 변환이라면
✅ Controller(Presentation)에서 호출
@PostMapping
public ResponseEntity<Void> create(@RequestBody CreateOrderRequest request) {
    CreateOrderCommand command = CreateOrderCommand.of(request);
    orderApplicationService.create(command);
    return ResponseEntity.ok().build();
}
이유

Application은 웹 모델(Request)을 몰라야 함

Application은 오직 Command만 받아야 함

Presentation 책임: 외부 입력을 내부 모델로 변환

👉 따라서 Request → Command 변환은 Controller에서 수행

2️⃣ Command → Domain 변환이라면
✅ Application Service에서 호출
@Transactional
public void create(CreateOrderCommand command) {
    Order order = OrderMapper.of(command);
    orderRepository.save(order);
}
이유

Command는 Application 모델

Domain 생성 책임은 Application에 있음

Aggregate 생성/조립은 Application의 역할

👉 따라서 Command → Domain 변환은 Application Service에서 수행

3️⃣ Domain → Response 변환이라면

보통 2가지 방식이 있습니다.

방식 A (권장) — Application에서 DTO로 변환 후 반환
public OrderDto getOrder(OrderQuery query) {
    Order order = orderRepository.findById(query.id());
    return OrderDto.from(order);
}

그리고 Controller는 그냥 반환.

👉 이 경우 Application이 DTO를 반환하므로
DTO는 Application 계층 모델이어야 함 (웹 모델 X)

방식 B — Controller에서 Response 변환
OrderDto dto = orderApplicationService.getOrder(query);
OrderResponse response = OrderResponse.from(dto);

👉 이 경우

Application DTO ↔ Response 변환은 Controller에서

🔥 핵심 원칙 정리
변환	어디서 수행?	이유
Request → Command	✅ Controller	외부 모델 변환 책임
Command → Domain	✅ Application	도메인 조립 책임
Domain → DTO	✅ Application	UseCase 결과 생성
DTO → Response	✅ Controller	외부 응답 변환


common
├── util
├── response
├── exception

global
├── config
├── web
│   ├── filter
│   ├── interceptor
│   └── advice


불변 Query 객체에서 생성 시 검증 (DDD 정석)
또는 Bean Validation 사용 (실무 최적)
👉 핵심:
"잘못된 객체는 애초에 생성되지 않게 한다"
CQRS라면 Query를 유스케이스 단위로 쪼개는 게 정석.

상세 조회용
public class DetailQuery {
    private final Long id;

    public DetailQuery(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id is required");
        }
        this.id = id;
    }
}

단어		핵심 느낌			결과 형태		사용 상황
Search		탐색				여러 개	조건 	기반 조회
Find		특정 대상 찾기		보통 1개		존재가 예상될 때
Retrieve	저장소에서 가져오기	1개 or 여러 개	단순 읽기
Inquiry		비즈니스 조회		상황 따라 다름	도메인/API
 */
package kr.co.soltech.groupware;