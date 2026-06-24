package kr.co.soltech.groupware.schdl.infrastructure.persistence;

import java.util.List;

import org.springframework.util.ObjectUtils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.schdl.domain.model.SchdlEntity;
import lombok.RequiredArgsConstructor;

/***
 * 일정 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomSchdlJpaCommandRepositoryImpl implements CustomSchdlJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 일정 등록/수정
	 */
	@Override
	public int upsertSchdl(SchdlEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					schdl_table target_tbl
				USING (
					SELECT
						:schdlId AS schdl_id,
						:schdlUserId AS schdl_user_id,
						:schdlSeCd AS schdl_se_cd,
						:schdlTtl AS schdl_ttl,
						:schdlCn AS schdl_cn,
						TO_TIMESTAMP(:schdlBgngDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS schdl_bgng_dt,
						TO_TIMESTAMP(:schdlEndDt, 'YYYY-MM-DD"T"HH24:MI:SS') AS schdl_end_dt,
						:schdlRlsYn AS schdl_rls_yn,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.schdl_id = source_tbl.schdl_id
				)
				WHEN MATCHED AND target_tbl.schdl_user_id = source_tbl.schdl_user_id THEN
				UPDATE SET
					schdl_user_id = source_tbl.schdl_user_id,
					schdl_se_cd = source_tbl.schdl_se_cd,
					schdl_bgng_dt = source_tbl.schdl_bgng_dt,
					schdl_end_dt = source_tbl.schdl_end_dt,
					schdl_ttl = source_tbl.schdl_ttl,
					schdl_cn = source_tbl.schdl_cn,
					schdl_rls_yn = source_tbl.schdl_rls_yn,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED AND schdl_user_id IS NOT NULL THEN
				INSERT (
					schdl_id,
					schdl_user_id,
					schdl_se_cd,
					schdl_bgng_dt,
					schdl_end_dt,
					schdl_ttl,
					schdl_cn,
					schdl_rls_yn,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.schdl_id,
					source_tbl.schdl_user_id,
					source_tbl.schdl_se_cd,
					source_tbl.schdl_bgng_dt,
					source_tbl.schdl_end_dt,
					source_tbl.schdl_ttl,
					source_tbl.schdl_cn,
					source_tbl.schdl_rls_yn,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("schdlUserId", entity.getSchdlUserId()).setParameter("schdlId", entity.getSchdlId())
				.setParameter("schdlSeCd", entity.getSchdlSeCd()).setParameter("schdlTtl", entity.getSchdlTtl())
				.setParameter("schdlCn", entity.getSchdlCn()).setParameter("schdlBgngDt", entity.getSchdlBgngDt())
				.setParameter("schdlEndDt", entity.getSchdlEndDt()).setParameter("schdlRlsYn", entity.getSchdlRlsYn())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 일정 등록/수정
	 */
	@Override
	public int upsertAllSchdl(List<SchdlEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<SchdlEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						schdl_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":schdlId").append(batchIdx).append(" AS schdl_id, \r\n");
				queryStr.append(":schdlUserId").append(batchIdx).append(" AS schdl_user_id, \r\n");
				queryStr.append(":schdlSeCd").append(batchIdx).append(" AS schdl_se_cd, \r\n");
				queryStr.append(":schdlTtl").append(batchIdx).append(" AS schdl_ttl, \r\n");
				queryStr.append(":schdlCn").append(batchIdx).append(" AS schdl_cn, \r\n");
				queryStr.append("TO_TIMESTAMP(:schdlBgngDt").append(batchIdx).append(", 'YYYY-MM-DD\"T\"HH24:MI:SS')")
						.append(" AS schdl_bgng_dt, \r\n");
				queryStr.append("TO_TIMESTAMP(:schdlEndDt").append(batchIdx).append(", 'YYYY-MM-DD\"T\"HH24:MI:SS')")
						.append(" AS schdl_end_dt, \r\n");
				queryStr.append(":schdlRlsYn").append(batchIdx).append(" AS schdl_rls_yn, \r\n");
				queryStr.append(":useYn").append(batchIdx).append(" AS use_yn, \r\n");
				queryStr.append("(:regDt").append(batchIdx).append(")::timestamp").append(" AS reg_dt, \r\n");
				queryStr.append(":rgtrId").append(batchIdx).append(" AS rgtr_id, \r\n");
				queryStr.append("(:mdfcnDt").append(batchIdx).append(")::timestamp").append(" AS mdfcn_dt, \r\n");
				queryStr.append(":mdfrId").append(batchIdx).append(" AS mdfr_id \r\n");
				if (batchIdx < entitySubList.size() - 1) {
					queryStr.append("UNION ALL \r\n");
				}
			}
			queryStr.append("""
					) source_tbl
					ON (
						target_tbl.schdl_id = source_tbl.schdl_id
					)
					WHEN MATCHED AND target_tbl.schdl_user_id = source_tbl.schdl_user_id THEN
					UPDATE SET
						schdl_user_id = source_tbl.schdl_user_id,
						schdl_se_cd = source_tbl.schdl_se_cd,
						schdl_bgng_dt = source_tbl.schdl_bgng_dt,
						schdl_end_dt = source_tbl.schdl_end_dt,
						schdl_ttl = source_tbl.schdl_ttl,
						schdl_cn = source_tbl.schdl_cn,
						schdl_rls_yn = source_tbl.schdl_rls_yn,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED AND schdl_user_id IS NOT NULL THEN
					INSERT (
						schdl_id,
						schdl_user_id,
						schdl_se_cd,
						schdl_bgng_dt,
						schdl_end_dt,
						schdl_ttl,
						schdl_cn,
						schdl_rls_yn,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.schdl_id,
						source_tbl.schdl_user_id,
						source_tbl.schdl_se_cd,
						source_tbl.schdl_bgng_dt,
						source_tbl.schdl_end_dt,
						source_tbl.schdl_ttl,
						source_tbl.schdl_cn,
						source_tbl.schdl_rls_yn,
						source_tbl.use_yn,
						source_tbl.reg_dt,
						source_tbl.rgtr_id,
						source_tbl.mdfcn_dt,
						source_tbl.mdfr_id
					)
					""");

			Query query = entityManager
					.createNativeQuery(queryStr.toString().stripIndent().replace("\t", " ").replace("\n", " "));

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				SchdlEntity entity = entitySubList.get(batchIdx);
				query.setParameter("schdlUserId" + batchIdx, entity.getSchdlUserId())
						.setParameter("schdlId" + batchIdx, entity.getSchdlId())
						.setParameter("schdlSeCd" + batchIdx, entity.getSchdlSeCd())
						.setParameter("schdlTtl" + batchIdx, entity.getSchdlTtl())
						.setParameter("schdlCn" + batchIdx, entity.getSchdlCn())
						.setParameter("schdlBgngDt" + batchIdx, entity.getSchdlBgngDt())
						.setParameter("schdlEndDt" + batchIdx, entity.getSchdlEndDt())
						.setParameter("schdlRlsYn" + batchIdx, entity.getSchdlRlsYn())
						.setParameter("useYn" + batchIdx, entity.getUseYn())
						.setParameter("regDt" + batchIdx, entity.getRegDt())
						.setParameter("rgtrId" + batchIdx, entity.getRgtrId())
						.setParameter("mdfcnDt" + batchIdx, entity.getMdfcnDt())
						.setParameter("mdfrId" + batchIdx, entity.getMdfrId());
			}
			updatedRows += query.executeUpdate();

			entityManager.flush();
			entityManager.clear();
		}

		return updatedRows;
	}

	/***
	 * 일정 삭제
	 */
	@Override
	public int delSchdl(SchdlEntity entity) throws Exception {
		StringBuilder whereQuery = new StringBuilder("");
		whereQuery.append(!ObjectUtils.isEmpty(entity.getSchdlUserId()) ? " AND schdlUserId = :schdlUserId"
				: " AND schdlRlsYn = 'Y'");

		String queryStr = """
				UPDATE
					SCHDL_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND schdlId = :schdlId
				""" + whereQuery;
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("schdlId", entity.getSchdlId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());
		if (!ObjectUtils.isEmpty(entity.getSchdlUserId())) {
			query.setParameter("schdlUserId", entity.getSchdlUserId());
		}

		return query.executeUpdate();
	}
}