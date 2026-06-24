package kr.co.soltech.groupware.atdc.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.atdc.domain.model.AtdcEntity;
import lombok.RequiredArgsConstructor;

/***
 * 근태 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtdcJpaCommandRepositoryImpl implements CustomAtdcJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 근태 등록/수정
	 */
	@Override
	public int upsertAtdc(AtdcEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					atdc_table target_tbl
				USING (
					SELECT
						:atdcUserId AS atdc_user_id,
						:atdcYmd AS atdc_ymd,
						:atdcTm AS atdc_tm,
						:atdcSeCd AS atdc_se_cd,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.atdc_user_id = source_tbl.atdc_user_id
					AND target_tbl.atdc_ymd = source_tbl.atdc_ymd
					AND target_tbl.atdc_tm = source_tbl.atdc_tm
					AND target_tbl.atdc_se_cd = source_tbl.atdc_se_cd
				)
				WHEN MATCHED THEN
				UPDATE SET
					atdc_se_cd = source_tbl.atdc_se_cd,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					atdc_user_id,
					atdc_ymd,
					atdc_tm,
					atdc_se_cd,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.atdc_user_id,
					source_tbl.atdc_ymd,
					source_tbl.atdc_tm,
					source_tbl.atdc_se_cd,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("atdcUserId", entity.getId().getAtdcUserId())
				.setParameter("atdcYmd", entity.getId().getAtdcYmd()).setParameter("atdcTm", entity.getId().getAtdcTm())
				.setParameter("atdcSeCd", entity.getId().getAtdcSeCd()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 근태 등록/수정
	 */
	@Override
	public int upsertAllAtdc(List<AtdcEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<AtdcEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						atdc_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":atdcUserId").append(batchIdx).append(" AS atdc_user_id, \r\n");
				queryStr.append(":atdcYmd").append(batchIdx).append(" AS atdc_ymd, \r\n");
				queryStr.append(":atdcTm").append(batchIdx).append(" AS atdc_tm, \r\n");
				queryStr.append(":atdcSeCd").append(batchIdx).append(" AS atdc_se_cd, \r\n");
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
						target_tbl.atdc_user_id = source_tbl.atdc_user_id
						AND target_tbl.atdc_ymd = source_tbl.atdc_ymd
						AND target_tbl.atdc_tm = source_tbl.atdc_tm
						AND target_tbl.atdc_se_cd = source_tbl.atdc_se_cd
					)
					WHEN MATCHED THEN
					UPDATE SET
						atdc_se_cd = source_tbl.atdc_se_cd,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						atdc_user_id,
						atdc_ymd,
						atdc_tm,
						atdc_se_cd,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.atdc_user_id,
						source_tbl.atdc_ymd,
						source_tbl.atdc_tm,
						source_tbl.atdc_se_cd,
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
				AtdcEntity entity = entitySubList.get(batchIdx);
				query.setParameter("atdcUserId" + batchIdx, entity.getId().getAtdcUserId())
						.setParameter("atdcYmd" + batchIdx, entity.getId().getAtdcYmd())
						.setParameter("atdcTm" + batchIdx, entity.getId().getAtdcTm())
						.setParameter("atdcSeCd" + batchIdx, entity.getId().getAtdcSeCd())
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
	 * 근태 삭제
	 */
	@Override
	public int delAtdc(AtdcEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					ATDC_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.atdcUserId = :atdcUserId
					AND id.atdcYmd = :atdcYmd
					AND id.atdcTm = :atdcTm
					AND id.atdcSeCd = :atdcSeCd
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("atdcUserId", entity.getId().getAtdcUserId())
				.setParameter("atdcYmd", entity.getId().getAtdcYmd()).setParameter("atdcTm", entity.getId().getAtdcTm())
				.setParameter("atdcSeCd", entity.getId().getAtdcSeCd()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}