package kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;
import lombok.RequiredArgsConstructor;

/***
 * 결재 의견 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzOpnnJpaCommandRepositoryImpl implements CustomAtrzOpnnJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 결재 의견 등록/수정
	 */
	@Override
	public int upsertAtrzOpnn(AtrzOpnnEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					atrz_opnn_table target_tbl
				USING (
					SELECT
						:opnnId AS opnn_id,
						:opnnUpId AS opnn_up_id,
						:docNo AS doc_no,
						:opnnCn AS opnn_cn,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.opnn_id = source_tbl.opnn_id
				)
				WHEN MATCHED AND target_tbl.rgtr_id = source_tbl.rgtr_id THEN
				UPDATE SET
					doc_no = source_tbl.doc_no,
					opnn_cn = source_tbl.opnn_cn,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED AND rgtr_id IS NOT NULL THEN
				INSERT (
					opnn_id,
					opnn_up_id,
					doc_no,
					opnn_cn,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.opnn_id,
					source_tbl.opnn_up_id,
					source_tbl.doc_no,
					source_tbl.opnn_cn,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("opnnId", entity.getOpnnId()).setParameter("opnnUpId", entity.getOpnnUpId())
				.setParameter("docNo", entity.getDocNo()).setParameter("opnnCn", entity.getOpnnCn())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 결재 의견 삭제
	 */
	@Override
	public int delAtrzOpnn(AtrzOpnnEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					ATRZ_OPNN_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND opnnId = :opnnId
					AND rgtrId = :rgtrId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("opnnId", entity.getOpnnId()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}