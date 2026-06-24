package kr.co.soltech.groupware.atrz.frm.infrastructure.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;
import lombok.RequiredArgsConstructor;

/***
 * 결재 양식 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAtrzFrmJpaCommandRepositoryImpl implements CustomAtrzFrmJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 결재 양식 등록/수정
	 */
	@Override
	public int upsertAtrzFrm(AtrzFrmEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					atrz_frm_table target_tbl
				USING (
					SELECT
						:docSeCd AS doc_se_cd,
						(:atrzFrmData)::jsonb AS atrz_frm_data,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.doc_se_cd = source_tbl.doc_se_cd
				)
				WHEN MATCHED THEN
				UPDATE SET
					atrz_frm_data = source_tbl.atrz_frm_data
				WHEN NOT MATCHED THEN
				INSERT (
					doc_se_cd,
					atrz_frm_data,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.doc_se_cd,
					source_tbl.atrz_frm_data,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		ObjectMapper objectMapper = new ObjectMapper();
		String atrzFrmData = objectMapper.writeValueAsString(entity.getAtrzFrmData());
		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("docSeCd", entity.getDocSeCd()).setParameter("atrzFrmData", atrzFrmData)
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 결재 양식 삭제
	 */
	@Override
	public int delAtrzFrm(AtrzFrmEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					ATRZ_FRM_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND docSeCd = :docSeCd
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("docSeCd", entity.getDocSeCd()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}