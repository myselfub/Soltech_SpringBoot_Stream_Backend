package kr.co.soltech.groupware.cmmncdclsf.infrastructure.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.cmmncdclsf.domain.model.CmmnCdClsfEntity;
import lombok.RequiredArgsConstructor;

/***
 * 공통코드 분류 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomCmmnCdClsfJpaCommandRepositoryImpl implements CustomCmmnCdClsfJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 공통코드 분류 등록/수정
	 */
	@Override
	public int upsertCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					cmmn_cd_clsf_table target_tbl
				USING (
					SELECT
						:cmmnCdClsfId AS cmmn_cd_clsf_id,
						:cmmnCdClsfNm AS cmmn_cd_clsf_nm,
						:cmmnCdClsfExpln AS cmmn_cd_clsf_expln,
						:cmmnCdClsfUserDfnVl1 AS cmmn_cd_clsf_user_dfn_vl1,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.cmmn_cd_clsf_id = source_tbl.cmmn_cd_clsf_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					cmmn_cd_clsf_nm = source_tbl.cmmn_cd_clsf_nm,
					cmmn_cd_clsf_expln = source_tbl.cmmn_cd_clsf_expln,
					cmmn_cd_clsf_user_dfn_vl1 = source_tbl.cmmn_cd_clsf_user_dfn_vl1,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					cmmn_cd_clsf_id,
					cmmn_cd_clsf_nm,
					cmmn_cd_clsf_expln,
					cmmn_cd_clsf_user_dfn_vl1,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.cmmn_cd_clsf_id,
					source_tbl.cmmn_cd_clsf_nm,
					source_tbl.cmmn_cd_clsf_expln,
					source_tbl.cmmn_cd_clsf_user_dfn_vl1,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("cmmnCdClsfId", entity.getCmmnCdClsfId())
				.setParameter("cmmnCdClsfNm", entity.getCmmnCdClsfNm())
				.setParameter("cmmnCdClsfExpln", entity.getCmmnCdClsfExpln())
				.setParameter("cmmnCdClsfUserDfnVl1", entity.getCmmnCdClsfUserDfnVl1())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 공통코드 분류 삭제
	 */
	@Override
	public int delCmmnCdClsf(CmmnCdClsfEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					CMMN_CD_CSLF_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND cmmnCdClsfId = :cmmnCdClsfId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("cmmnCdClsfId", entity.getCmmnCdClsfId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}