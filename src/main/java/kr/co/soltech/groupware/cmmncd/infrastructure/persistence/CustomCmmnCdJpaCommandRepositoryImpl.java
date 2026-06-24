package kr.co.soltech.groupware.cmmncd.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.cmmncd.domain.model.CmmnCdEntity;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomCmmnCdJpaCommandRepositoryImpl implements CustomCmmnCdJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 공통코드 등록/수정
	 */
	@Override
	public int upsertCmmnCd(CmmnCdEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					cmmn_cd_table target_tbl
				USING (
					SELECT
						:cmmnCdClsfId AS cmmn_cd_clsf_id,
						:cmmnCdId AS cmmn_cd_id,
						:cmmnCdNm AS cmmn_cd_nm,
						:cmmnCdExpln AS cmmn_cd_expln,
						:cmmnCdUpClsfId AS cmmn_cd_up_clsf_id,
						:cmmnCdUpId AS cmmn_cd_up_id,
						:cmmnCdClsfUserDfnVl1 AS cmmn_cd_clsf_user_dfn_vl1,
						:cmmnCdClsfUserDfnVl2 AS cmmn_cd_clsf_user_dfn_vl2,
						:cmmnCdClsfUserDfnVl3 AS cmmn_cd_clsf_user_dfn_vl3,
						:cmmnCdSortNo AS cmmn_cd_sort_no,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.cmmn_cd_clsf_id = source_tbl.cmmn_cd_clsf_id
					AND target_tbl.cmmn_cd_id = source_tbl.cmmn_cd_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					cmmn_cd_nm = source_tbl.cmmn_cd_nm,
					cmmn_cd_expln = source_tbl.cmmn_cd_expln,
					cmmn_cd_up_clsf_id = source_tbl.cmmn_cd_up_clsf_id,
					cmmn_cd_up_id = source_tbl.cmmn_cd_up_id,
					cmmn_cd_clsf_user_dfn_vl1 = source_tbl.cmmn_cd_clsf_user_dfn_vl1,
					cmmn_cd_clsf_user_dfn_vl2 = source_tbl.cmmn_cd_clsf_user_dfn_vl2,
					cmmn_cd_clsf_user_dfn_vl3 = source_tbl.cmmn_cd_clsf_user_dfn_vl3,
					cmmn_cd_sort_no = source_tbl.cmmn_cd_sort_no,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					cmmn_cd_clsf_id,
					cmmn_cd_id,
					cmmn_cd_nm,
					cmmn_cd_expln,
					cmmn_cd_up_clsf_id,
					cmmn_cd_up_id,
					cmmn_cd_clsf_user_dfn_vl1,
					cmmn_cd_clsf_user_dfn_vl2,
					cmmn_cd_clsf_user_dfn_vl3,
					cmmn_cd_sort_no,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.cmmn_cd_clsf_id,
					source_tbl.cmmn_cd_id,
					source_tbl.cmmn_cd_nm,
					source_tbl.cmmn_cd_expln,
					source_tbl.cmmn_cd_up_clsf_id,
					source_tbl.cmmn_cd_up_id,
					source_tbl.cmmn_cd_clsf_user_dfn_vl1,
					source_tbl.cmmn_cd_clsf_user_dfn_vl2,
					source_tbl.cmmn_cd_clsf_user_dfn_vl3,
					source_tbl.cmmn_cd_sort_no,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("cmmnCdClsfId", entity.getId().getCmmnCdClsfId())
				.setParameter("cmmnCdId", entity.getId().getCmmnCdId()).setParameter("cmmnCdNm", entity.getCmmnCdNm())
				.setParameter("cmmnCdExpln", entity.getCmmnCdExpln())
				.setParameter("cmmnCdUpClsfId", entity.getCmmnCdUpClsfId())
				.setParameter("cmmnCdUpId", entity.getCmmnCdUpId())
				.setParameter("cmmnCdUserDfnVl1", entity.getCmmnCdUserDfnVl1())
				.setParameter("cmmnCdUserDfnVl2", entity.getCmmnCdUserDfnVl2())
				.setParameter("cmmnCdUserDfnVl3", entity.getCmmnCdUserDfnVl3())
				.setParameter("cmmnCdSortNo", entity.getCmmnCdSortNo()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 공통코드 등록/수정
	 */
	@Override
	public int upsertAllCmmnCd(List<CmmnCdEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<CmmnCdEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						cmmn_cd_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":cmmnCdClsfId").append(batchIdx).append(" AS cmmn_cd_clsf_id, \r\n");
				queryStr.append(":cmmnCdId").append(batchIdx).append(" AS cmmn_cd_id, \r\n");
				queryStr.append(":cmmnCdNm").append(batchIdx).append(" AS cmmn_cd_nm, \r\n");
				queryStr.append(":cmmnCdExpln").append(batchIdx).append(" AS cmmn_cd_expln, \r\n");
				queryStr.append(":cmmnCdUpClsfId").append(batchIdx).append(" AS cmmn_cd_up_clsf_id, \r\n");
				queryStr.append(":cmmnCdUpId").append(batchIdx).append(" AS cmmn_cd_up_id, \r\n");
				queryStr.append("cmmnCdClsfUserDfnVl1").append(batchIdx).append(" AS cmmn_cd_clsf_user_dfn_vl1, \r\n");
				queryStr.append("cmmnCdClsfUserDfnVl2").append(batchIdx).append(" AS cmmn_cd_clsf_user_dfn_vl2, \r\n");
				queryStr.append("cmmnCdClsfUserDfnVl3").append(batchIdx).append(" AS cmmn_cd_clsf_user_dfn_vl3, \r\n");
				queryStr.append("cmmnCdSortNo").append(batchIdx).append(" AS cmmn_cd_sort_no, \r\n");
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
					ON (
						target_tbl.cmmn_cd_clsf_id = source_tbl.cmmn_cd_clsf_id
						AND target_tbl.cmmn_cd_id = source_tbl.cmmn_cd_id
					)
					WHEN MATCHED THEN
					UPDATE SET
						cmmn_cd_nm = source_tbl.cmmn_cd_nm,
						cmmn_cd_expln = source_tbl.cmmn_cd_expln,
						cmmn_cd_up_clsf_id = source_tbl.cmmn_cd_up_clsf_id,
						cmmn_cd_up_id = source_tbl.cmmn_cd_up_id,
						cmmn_cd_clsf_user_dfn_vl1 = source_tbl.cmmn_cd_clsf_user_dfn_vl1,
						cmmn_cd_clsf_user_dfn_vl2 = source_tbl.cmmn_cd_clsf_user_dfn_vl2,
						cmmn_cd_clsf_user_dfn_vl3 = source_tbl.cmmn_cd_clsf_user_dfn_vl3,
						cmmn_cd_sort_no = source_tbl.cmmn_cd_sort_no,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						cmmn_cd_clsf_id,
						cmmn_cd_id,
						cmmn_cd_nm,
						cmmn_cd_expln,
						cmmn_cd_up_clsf_id,
						cmmn_cd_up_id,
						cmmn_cd_clsf_user_dfn_vl1,
						cmmn_cd_clsf_user_dfn_vl2,
						cmmn_cd_clsf_user_dfn_vl3,
						cmmn_cd_sort_no,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.cmmn_cd_clsf_id,
						source_tbl.cmmn_cd_id,
						source_tbl.cmmn_cd_nm,
						source_tbl.cmmn_cd_expln,
						source_tbl.cmmn_cd_up_clsf_id,
						source_tbl.cmmn_cd_up_id,
						source_tbl.cmmn_cd_clsf_user_dfn_vl1,
						source_tbl.cmmn_cd_clsf_user_dfn_vl2,
						source_tbl.cmmn_cd_clsf_user_dfn_vl3,
						source_tbl.cmmn_cd_sort_no,
						source_tbl.use_yn,
						source_tbl.reg_dt,
						source_tbl.rgtr_id,
						source_tbl.mdfcn_dt,
						source_tbl.mdfr_id
						""");

			Query query = entityManager
					.createNativeQuery(queryStr.toString().stripIndent().replace("\t", " ").replace("\n", " "));

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				CmmnCdEntity entity = entitySubList.get(batchIdx);
				query.setParameter("cmmnCdClsfId" + batchIdx, entity.getId().getCmmnCdClsfId())
						.setParameter("cmmnCdId" + batchIdx, entity.getId().getCmmnCdId())
						.setParameter("cmmnCdNm" + batchIdx, entity.getCmmnCdNm())
						.setParameter("cmmnCdExpln" + batchIdx, entity.getCmmnCdExpln())
						.setParameter("cmmnCdUpClsfId" + batchIdx, entity.getCmmnCdUpClsfId())
						.setParameter("cmmnCdUpId" + batchIdx, entity.getCmmnCdUpId())
						.setParameter("cmmnCdUserDfnVl1" + batchIdx, entity.getCmmnCdUserDfnVl1())
						.setParameter("cmmnCdUserDfnVl2" + batchIdx, entity.getCmmnCdUserDfnVl2())
						.setParameter("cmmnCdUserDfnVl3" + batchIdx, entity.getCmmnCdUserDfnVl3())
						.setParameter("cmmnCdSortNo" + batchIdx, entity.getCmmnCdSortNo())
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
	 * 공통코드 삭제
	 */
	@Override
	public int delCmmnCd(CmmnCdEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					CMMN_CD_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.cmmnCdClsfId = :cmmnCdClsfId
					AND id.cmmnCdId = :cmmnCdId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("cmmnCdClsfId", entity.getId().getCmmnCdClsfId())
				.setParameter("cmmnCdId", entity.getId().getCmmnCdId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}