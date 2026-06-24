package kr.co.soltech.groupware.menu.infrastructure.persistence;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import kr.co.soltech.groupware.global.repository.CustomCntRepository;
import kr.co.soltech.groupware.menu.application.dto.MenuFindQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.menu.presentation.dto.MenuResponse;
import lombok.RequiredArgsConstructor;

/***
 * 메뉴 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomMenuJpaQueryRepositoryImpl implements CustomMenuJpaQueryRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 페이징 개수 커스텀 레파지토리 인터페이스
	 */
	private final CustomCntRepository customCntRepository;

	/***
	 * 메뉴 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<MenuResponse> srchMenu(MenuSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuId()) ? "AND menuId LIKE '%' || :menuId || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuNm()) ? "AND menuNm LIKE '%' || :menuNm || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuUrl()) ? "AND menuUrl LIKE '%' || :menuUrl || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuApiYn()) ? "AND menuApiYn = :menuApiYn \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.menuPopupYn()) ? "AND menuPopupYn = :menuPopupYn \r\n" : "");

		String queryStr = """
				SELECT
					menuId AS menu_id,
					menuNm AS menu_nm,
					menuExpln AS menu_expln,
					menuUrl AS menu_url,
					upMenuId AS up_menu_id,
					menuDpth AS menu_dpth,
					menuApiYn AS menu_api_yn,
					menuPopupYn AS menu_popup_yn,
					menuUserDfnVl AS menu_user_dfn_vl,
					menuBgngYmd AS menu_bgng_ymd,
					menuEndYmd AS menu_end_ymd,
					menuSn AS menu_sn,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					MENU_TABLE menu_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					menu_sn,
					menu_id
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					MENU_TABLE menu_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.menuId())) {
			typedQuery.setParameter("menuId", dto.menuId());
			countTypedQuery.setParameter("menuId", dto.menuId());
		}
		if (!ObjectUtils.isEmpty(dto.menuNm())) {
			typedQuery.setParameter("menuNm", dto.menuNm());
			countTypedQuery.setParameter("menuNm", dto.menuNm());
		}
		if (!ObjectUtils.isEmpty(dto.menuUrl())) {
			typedQuery.setParameter("menuUrl", dto.menuUrl());
			countTypedQuery.setParameter("menuUrl", dto.menuUrl());
		}
		if (!ObjectUtils.isEmpty(dto.menuApiYn())) {
			typedQuery.setParameter("menuApiYn", dto.menuApiYn());
			countTypedQuery.setParameter("menuApiYn", dto.menuApiYn());
		}
		if (!ObjectUtils.isEmpty(dto.menuPopupYn())) {
			typedQuery.setParameter("menuPopupYn", dto.menuPopupYn());
			countTypedQuery.setParameter("menuPopupYn", dto.menuPopupYn());
		}
		if (!ObjectUtils.isEmpty(pageable)) {
			typedQuery.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			typedQuery.setMaxResults(pageable.getPageSize());
		}

		List<Map> queryResult = typedQuery.getResultList();
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		long countQueryResult = 0;
		if (!ObjectUtils.isEmpty(pageable)) {
			countQueryResult = customCntRepository.getMenuCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<MenuResponse>(
				objectMapper.convertValue(queryResult, new TypeReference<List<MenuResponse>>() {
				}), pageable, countQueryResult);
	}

	/***
	 * 메뉴 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public MenuResponse findMenu(MenuFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					menuId AS menu_id,
					menuNm AS menu_nm,
					menuExpln AS menu_expln,
					menuUrl AS menu_url,
					upMenuId AS up_menu_id,
					menuDpth AS menu_dpth,
					menuApiYn AS menu_api_yn,
					menuPopupYn AS menu_popup_yn,
					menuUserDfnVl AS menu_user_dfn_vl,
					menuBgngYmd AS menu_bgng_ymd,
					menuEndYmd AS menu_end_ymd,
					menuSn AS menu_sn,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					MENU_TABLE menu_tbl
				WHERE
					useYn = 'Y'
					AND menuId = :menuId
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("menuId", dto.menuId());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<MenuResponse>() {
		});
	}
}