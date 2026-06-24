package kr.co.soltech.groupware.vctn.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import lombok.RequiredArgsConstructor;

/***
 * 휴가 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomVctnJpaCommandRepositoryImpl implements CustomVctnJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 휴가 등록/수정
	 */
	@Override
	public int upsertVctn(VctnEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					vctn_table target_tbl
				USING (
					SELECT
						:vctnUserId AS vctn_user_id,
						:vctnSeCd AS vctn_se_cd,
						:vctnBgngYmd AS vctn_bgng_ymd,
						:vctnEndYmd AS vctn_end_ymd,
						:vctnUseCnt AS vctn_use_cnt,
						:atrzDocNo AS atrz_doc_no,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.vctn_user_id = source_tbl.vctn_user_id
					AND target_tbl.vctn_se_cd = source_tbl.vctn_se_cd
					AND target_tbl.vctn_bgng_ymd = source_tbl.vctn_bgng_ymd
				)
				WHEN MATCHED THEN
				UPDATE SET
					vctn_end_ymd = source_tbl.vctn_end_ymd,
					vctn_use_cnt = source_tbl.vctn_use_cnt,
					atrz_doc_no = source_tbl.atrz_doc_no,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					vctn_user_id,
					vctn_se_cd,
					vctn_bgng_ymd,
					vctn_end_ymd,
					vctn_use_cnt,
					atrz_doc_no,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.vctn_user_id,
					source_tbl.vctn_se_cd,
					source_tbl.vctn_bgng_ymd,
					source_tbl.vctn_end_ymd,
					source_tbl.vctn_use_cnt,
					source_tbl.atrz_doc_no,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("vctnUserId", entity.getId().getVctnUserId())
				.setParameter("vctnSeCd", entity.getId().getVctnSeCd())
				.setParameter("vctnBgngYmd", entity.getId().getVctnBgngYmd())
				.setParameter("vctnEndYmd", entity.getVctnEndYmd()).setParameter("vctnUseCnt", entity.getVctnUseCnt())
				.setParameter("atrzDocNo", entity.getAtrzDocNo()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 휴가 등록/수정
	 */
	@Override
	public int upsertAllVctn(List<VctnEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<VctnEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						vctn_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":vctnUserId").append(batchIdx).append(" AS vctn_user_id, \r\n");
				queryStr.append(":vctnSeCd").append(batchIdx).append(" AS vctn_se_cd, \r\n");
				queryStr.append(":vctnBgngYmd").append(batchIdx).append(" AS vctn_bgng_ymd, \r\n");
				queryStr.append(":vctnEndYmd").append(batchIdx).append(" AS vctn_end_ymd, \r\n");
				queryStr.append(":vctnUseCnt").append(batchIdx).append(" AS vctn_use_cnt, \r\n");
				queryStr.append(":atrzDocNo").append(batchIdx).append(" AS atrz_doc_no, \r\n");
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
						target_tbl.vctn_user_id = source_tbl.vctn_user_id
						AND target_tbl.vctn_se_cd = source_tbl.vctn_se_cd
						AND target_tbl.vctn_bgng_ymd = source_tbl.vctn_bgng_ymd
					)
					WHEN MATCHED THEN
					UPDATE SET
						vctn_end_ymd = source_tbl.vctn_end_ymd,
						vctn_use_cnt = source_tbl.vctn_use_cnt,
						atrz_doc_no = source_tbl.atrz_doc_no,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						vctn_user_id,
						vctn_se_cd,
						vctn_bgng_ymd,
						vctn_end_ymd,
						vctn_use_cnt,
						atrz_doc_no,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.vctn_user_id,
						source_tbl.vctn_se_cd,
						source_tbl.vctn_bgng_ymd,
						source_tbl.vctn_end_ymd,
						source_tbl.vctn_use_cnt,
						source_tbl.atrz_doc_no,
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
				VctnEntity entity = entitySubList.get(batchIdx);
				query.setParameter("vctnUserId" + batchIdx, entity.getId().getVctnUserId())
						.setParameter("vctnSeCd" + batchIdx, entity.getId().getVctnSeCd())
						.setParameter("vctnBgngYmd" + batchIdx, entity.getId().getVctnBgngYmd())
						.setParameter("vctnEndYmd" + batchIdx, entity.getVctnEndYmd())
						.setParameter("vctnUseCnt" + batchIdx, entity.getVctnUseCnt())
						.setParameter("atrzDocNo" + batchIdx, entity.getAtrzDocNo())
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
	 * 휴가 삭제
	 */
	@Override
	public int delVctn(VctnEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					VCTN_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.vctnUserId = :vctnUserId
					AND id.vctnSeCd = :vctnSeCd
					AND id.vctnBgngYmd = :vctnBgngYmd
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("vctnUserId", entity.getId().getVctnUserId())
				.setParameter("vctnSeCd", entity.getId().getVctnSeCd())
				.setParameter("vctnBgngYmd", entity.getId().getVctnBgngYmd())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}