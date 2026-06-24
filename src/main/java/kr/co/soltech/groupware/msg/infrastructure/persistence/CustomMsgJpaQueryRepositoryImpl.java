package kr.co.soltech.groupware.msg.infrastructure.persistence;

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
import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;
import lombok.RequiredArgsConstructor;

/***
 * 메세지 커스텀 JPA Query 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomMsgJpaQueryRepositoryImpl implements CustomMsgJpaQueryRepository {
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
	 * 메세지 목록 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public Page<MsgResponse> srchMsg(MsgSrchQuery dto, Pageable pageable) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(dto.msgLang()) ? "AND id.msgLang LIKE '%' || :msgLang || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.msgClsf()) ? "AND id.msgClsf LIKE '%' || :msgClsf || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.msgCd()) ? "AND id.msgCd LIKE '%' || :msgCd || '%' \r\n" : "");
		whereQuery.append(!ObjectUtils.isEmpty(dto.msgNm()) ? "AND msgNm LIKE '%' || :msgNm || '%' \r\n" : "");

		String queryStr = """
				SELECT
					id.msgLang AS msg_lang,
					id.msgClsf AS msg_clsf,
					id.msgCd AS msg_cd,
					msgNm AS msg_nm,
					msgCn AS msg_cn,
					msgUserDfnVl1 AS msg_user_dfn_vl1,
					msgUserDfnVl2 AS msg_user_dfn_vl2,
					msgUserDfnVl3 AS msg_user_dfn_vl3,
					msgUserDfnVl4 AS msg_user_dfn_vl4,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					MSG_TABLE msg_tbl
				WHERE
					useYn = 'Y'
					""" + whereQuery.toString() + """
				ORDER BY
					msg_lang,
					msg_clsf,
					msg_cd
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class);

		String countQueryStr = """
				SELECT
					COUNT(1)
				FROM
					MSG_TABLE msg_tbl
				WHERE
					useYn = 'Y'
				""" + whereQuery.toString();
		TypedQuery<Long> countTypedQuery = entityManager.createQuery(countQueryStr, Long.class);

		if (!ObjectUtils.isEmpty(dto.msgLang())) {
			typedQuery.setParameter("msgLang", dto.msgLang());
			countTypedQuery.setParameter("msgLang", dto.msgLang());
		}
		if (!ObjectUtils.isEmpty(dto.msgClsf())) {
			typedQuery.setParameter("msgClsf", dto.msgClsf());
			countTypedQuery.setParameter("msgClsf", dto.msgClsf());
		}
		if (!ObjectUtils.isEmpty(dto.msgCd())) {
			typedQuery.setParameter("msgCd", dto.msgCd());
			countTypedQuery.setParameter("msgCd", dto.msgCd());
		}
		if (!ObjectUtils.isEmpty(dto.msgNm())) {
			typedQuery.setParameter("msgNm", dto.msgNm());
			countTypedQuery.setParameter("msgNm", dto.msgNm());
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
			countQueryResult = customCntRepository.getMsgCnt(countTypedQuery, dto);
		} else {
			countQueryResult = queryResult.size();
			pageable = PageRequest.of(0, queryResult.size() == 0 ? 1 : queryResult.size());
		}

		return new PageImpl<MsgResponse>(objectMapper.convertValue(queryResult, new TypeReference<List<MsgResponse>>() {
		}), pageable, countQueryResult);
	}

	/***
	 * 메세지 상세 조회
	 */
	@SuppressWarnings("rawtypes")
	@Override
	public MsgResponse findMsg(MsgFindQuery dto) throws Exception {
		String queryStr = """
				SELECT
					id.msgLang AS msg_lang,
					id.msgClsf AS msg_clsf,
					id.msgCd AS msg_cd,
					msgNm AS msg_nm,
					msgCn AS msg_cn,
					msgUserDfnVl1 AS msg_user_dfn_vl1,
					msgUserDfnVl2 AS msg_user_dfn_vl2,
					msgUserDfnVl3 AS msg_user_dfn_vl3,
					msgUserDfnVl4 AS msg_user_dfn_vl4,
					useYn AS use_yn,
					regDt AS reg_dt,
					rgtrId AS rgtr_id,
					mdfcnDt AS mdfcn_dt,
					mdfrId AS mdfr_id
				FROM
					MSG_TABLE msg_tbl
				WHERE
					useYn = 'Y'
					AND id.msgLang = :msgLang
					AND id.msgClsf = :msgClsf
					AND id.msgCd = :msgCd
				""";

		TypedQuery<Map> typedQuery = entityManager
				.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "), Map.class)
				.setParameter("msgLang", dto.msgLang()).setParameter("msgClsf", dto.msgClsf())
				.setParameter("msgCd", dto.msgCd());

		Map queryResult = typedQuery.getResultList().stream().findFirst().orElse(null);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		return objectMapper.convertValue(queryResult, new TypeReference<MsgResponse>() {
		});
	}
}