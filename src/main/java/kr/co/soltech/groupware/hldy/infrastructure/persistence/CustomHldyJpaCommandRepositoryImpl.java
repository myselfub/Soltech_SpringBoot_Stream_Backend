package kr.co.soltech.groupware.hldy.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.hldy.domain.model.HldyEntity;
import lombok.RequiredArgsConstructor;

/***
 * 휴일 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomHldyJpaCommandRepositoryImpl implements CustomHldyJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 휴일 등록/수정
	 */
	@Override
	public int upsertHldy(HldyEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					hldy_table target_tbl
				USING (
					SELECT
						:hldyYmd AS hldy_ymd,
						:hldyYmdSn AS hldy_ymd_sn,
						:hldyNm AS hldy_nm,
						:hldyRmrk AS hldy_rmrk,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.hldy_ymd = source_tbl.hldy_ymd
					AND target_tbl.hldy_ymd_sn = source_tbl.hldy_ymd_sn
				)
				WHEN MATCHED THEN
				UPDATE SET
					hldy_nm = source_tbl.hldy_nm,
					hldy_rmrk = source_tbl.hldy_rmrk,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					hldy_ymd,
					hldy_ymd_sn,
					hldy_nm,
					hldy_rmrk,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.hldy_ymd,
					source_tbl.hldy_ymd_sn,
					source_tbl.hldy_nm,
					source_tbl.hldy_rmrk,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";
		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("hldyYmd", entity.getId().getHldyYmd())
				.setParameter("hldyYmdSn", entity.getId().getHldyYmdSn())
				.setParameter("hldyNm", entity.getHldyNm()).setParameter("hldyRmrk", entity.getHldyRmrk())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 휴일 등록/수정
	 */
	@Override
	public int upsertAllHldy(List<HldyEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<HldyEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						hldy_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":hldyYmd").append(batchIdx).append(" AS hldy_ymd, \r\n");
				queryStr.append(":hldyYmdSn").append(batchIdx).append(" AS hldy_ymd_sn, \r\n");
				queryStr.append(":hldyNm").append(batchIdx).append(" AS hldy_nm, \r\n");
				queryStr.append(":hldyRmrk").append(batchIdx).append(" AS hldy_rmrk, \r\n");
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
						target_tbl.hldy_ymd = source_tbl.hldy_ymd
						AND target_tbl.hldy_ymd_sn = source_tbl.hldy_ymd_sn
					)
					WHEN MATCHED THEN
					UPDATE SET
						hldy_nm = source_tbl.hldy_nm,
						hldy_rmrk = source_tbl.hldy_rmrk,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						hldy_ymd,
						hldy_ymd_sn,
						hldy_nm,
						hldy_rmrk,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.hldy_ymd,
						source_tbl.hldy_ymd_sn,
						source_tbl.hldy_nm,
						source_tbl.hldy_rmrk,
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
				HldyEntity entity = entitySubList.get(batchIdx);
				query.setParameter("hldyYmd" + batchIdx, entity.getId().getHldyYmd())
						.setParameter("hldyYmdSn" + batchIdx, entity.getId().getHldyYmdSn())
						.setParameter("hldyNm" + batchIdx, entity.getHldyNm())
						.setParameter("hldyRmrk" + batchIdx, entity.getHldyRmrk())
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
	 * 휴일 삭제
	 */
	@Override
	public int delHldy(HldyEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					HLDY_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.hldyYmd = :hldyYmd
					AND id.hldyYmdSn = :hldyYmdSn
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("hldyYmd", entity.getId().getHldyYmd())
				.setParameter("hldyYmdSn", entity.getId().getHldyYmdSn())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}