package kr.co.soltech.groupware.msg.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import lombok.RequiredArgsConstructor;

/***
 * 메세지 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomMsgJpaCommandRepositoryImpl implements CustomMsgJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 메세지 등록/수정
	 */
	@Override
	public int upsertMsg(MsgEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					msg_table target_tbl
				USING (
					SELECT
						:msgLang AS msg_lang,
						:msgClsf AS msg_clsf,
						:msgCd AS msg_cd,
						:msgNm AS msg_nm,
						:msgCn AS msg_cn,
						:msgUserDfnVl1 AS msg_user_dfn_vl1,
						:msgUserDfnVl2 AS msg_user_dfn_vl2,
						:msgUserDfnVl3 AS msg_user_dfn_vl3,
						:msgUserDfnVl4 AS msg_user_dfn_vl4,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.msg_lang = source_tbl.msg_lang
					AND target_tbl.msg_clsf = source_tbl.msg_clsf
					AND target_tbl.msg_cd = source_tbl.msg_cd
				)
				WHEN MATCHED THEN
				UPDATE SET
					msg_nm = source_tbl.msg_nm,
					msg_cn = source_tbl.msg_cn,
					msg_user_dfn_vl1 = source_tbl.msg_user_dfn_vl1,
					msg_user_dfn_vl2 = source_tbl.msg_user_dfn_vl2,
					msg_user_dfn_vl3 = source_tbl.msg_user_dfn_vl3,
					msg_user_dfn_vl4 = source_tbl.msg_user_dfn_vl4,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					msg_lang,
					msg_clsf,
					msg_cd,
					msg_nm,
					msg_cn,
					msg_user_dfn_vl1,
					msg_user_dfn_vl2,
					msg_user_dfn_vl3,
					msg_user_dfn_vl4,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.msg_lang,
					source_tbl.msg_clsf,
					source_tbl.msg_cd,
					source_tbl.msg_nm,
					source_tbl.msg_cn,
					source_tbl.msg_user_dfn_vl1,
					source_tbl.msg_user_dfn_vl2,
					source_tbl.msg_user_dfn_vl3,
					source_tbl.msg_user_dfn_vl4,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("msgLang", entity.getId().getMsgLang())
				.setParameter("msgClsf", entity.getId().getMsgClsf()).setParameter("msgCd", entity.getId().getMsgCd())
				.setParameter("msgNm", entity.getMsgNm()).setParameter("msgCn", entity.getMsgCn())
				.setParameter("msgUserDfnVl1", entity.getMsgUserDfnVl1())
				.setParameter("msgUserDfnVl2", entity.getMsgUserDfnVl2())
				.setParameter("msgUserDfnVl3", entity.getMsgUserDfnVl3())
				.setParameter("msgUserDfnVl4", entity.getMsgUserDfnVl4()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 메세지 등록/수정
	 */
	@Override
	public int upsertAllMsg(List<MsgEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<MsgEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						msg_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":msgLang").append(batchIdx).append(" AS msg_lang, \r\n");
				queryStr.append(":msgClsf").append(batchIdx).append(" AS msg_clsf, \r\n");
				queryStr.append(":msgCd").append(batchIdx).append(" AS msg_cd, \r\n");
				queryStr.append(":msgNm").append(batchIdx).append(" AS msg_nm, \r\n");
				queryStr.append(":msgCn").append(batchIdx).append(" AS msg_cn, \r\n");
				queryStr.append(":msgUserDfnVl1").append(batchIdx).append(" AS msg_user_dfn_vl1, \r\n");
				queryStr.append(":msgUserDfnVl2").append(batchIdx).append(" AS msg_user_dfn_vl2, \r\n");
				queryStr.append(":msgUserDfnVl3").append(batchIdx).append(" AS msg_user_dfn_vl3, \r\n");
				queryStr.append(":msgUserDfnVl4").append(batchIdx).append(" AS msg_user_dfn_vl4, \r\n");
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
						target_tbl.msg_lang = source_tbl.msg_lang
						AND target_tbl.msg_clsf = source_tbl.msg_clsf
						AND target_tbl.msg_cd = source_tbl.msg_cd
					)
					WHEN MATCHED THEN
					UPDATE SET
						msg_nm = source_tbl.msg_nm,
						msg_cn = source_tbl.msg_cn,
						msg_user_dfn_vl1 = source_tbl.msg_user_dfn_vl1,
						msg_user_dfn_vl2 = source_tbl.msg_user_dfn_vl2,
						msg_user_dfn_vl3 = source_tbl.msg_user_dfn_vl3,
						msg_user_dfn_vl4 = source_tbl.msg_user_dfn_vl4,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						msg_lang,
						msg_clsf,
						msg_cd,
						msg_nm,
						msg_cn,
						msg_user_dfn_vl1,
						msg_user_dfn_vl2,
						msg_user_dfn_vl3,
						msg_user_dfn_vl4,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.msg_lang,
						source_tbl.msg_clsf,
						source_tbl.msg_cd,
						source_tbl.msg_nm,
						source_tbl.msg_cn,
						source_tbl.msg_user_dfn_vl1,
						source_tbl.msg_user_dfn_vl2,
						source_tbl.msg_user_dfn_vl3,
						source_tbl.msg_user_dfn_vl4,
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
				MsgEntity entity = entitySubList.get(batchIdx);

				query.setParameter("msgLang" + batchIdx, entity.getId().getMsgLang())
						.setParameter("msgClsf" + batchIdx, entity.getId().getMsgClsf())
						.setParameter("msgCd" + batchIdx, entity.getId().getMsgCd())
						.setParameter("msgNm" + batchIdx, entity.getMsgNm())
						.setParameter("msgCn" + batchIdx, entity.getMsgCn())
						.setParameter("msgUserDfnVl1" + batchIdx, entity.getMsgUserDfnVl1())
						.setParameter("msgUserDfnVl2" + batchIdx, entity.getMsgUserDfnVl2())
						.setParameter("msgUserDfnVl3" + batchIdx, entity.getMsgUserDfnVl3())
						.setParameter("msgUserDfnVl4" + batchIdx, entity.getMsgUserDfnVl4())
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
	 * 메세지 삭제
	 */
	@Override
	public int delMsg(MsgEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					MSG_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.msgLang = :msgLang
					AND id.msgClsf = :msgClsf
					AND id.msgCd = :msgCd
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("msgLang", entity.getId().getMsgLang())
				.setParameter("msgClsf", entity.getId().getMsgClsf()).setParameter("msgCd", entity.getId().getMsgCd())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}