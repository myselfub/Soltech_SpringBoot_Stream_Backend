package kr.co.soltech.groupware.authrt.infrastructure.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.authrt.domain.model.AuthrtEntity;
import lombok.RequiredArgsConstructor;

/***
 * 권한 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomAuthrtJpaCommandRepositoryImpl implements CustomAuthrtJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 권한 등록/수정
	 */
	@Override
	public int upsertAuthrt(AuthrtEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					authrt_table target_tbl
				USING (
					SELECT
						:authrtSeCd AS authrt_se_cd,
						:menuId AS menu_id,
						:authrtBgngYmd AS authrt_bgng_ymd,
						:authrtEndYmd AS authrt_end_ymd,
						:mthdList AS mthd_list,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.authrt_se_cd = source_tbl.authrt_se_cd
					AND target_tbl.menu_id = source_tbl.menu_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					authrt_bgng_ymd = source_tbl.authrt_bgng_ymd,
					authrt_end_ymd = source_tbl.authrt_end_ymd,
					mthd_list = source_tbl.mthd_list,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					authrt_se_cd,
					menu_id,
					authrt_bgng_ymd,
					authrt_end_ymd,
					mthd_list,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.authrt_se_cd,
					source_tbl.menu_id,
					source_tbl.authrt_bgng_ymd,
					source_tbl.authrt_end_ymd,
					source_tbl.mthd_list,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("authrtSeCd", entity.getId().getAuthrtSeCd())
				.setParameter("menuId", entity.getId().getMenuId())
				.setParameter("authrtBgngYmd", entity.getAuthrtBgngYmd())
				.setParameter("authrtEndYmd", entity.getAuthrtEndYmd()).setParameter("mthdList", entity.getMthdList())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 권한 삭제
	 */
	@Override
	public int delAuthrt(AuthrtEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					AUTHRT_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND id.authrtSeCd = :authrtSeCd
					AND id.menuId = :menuId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("authrtSeCd", entity.getId().getAuthrtSeCd())
				.setParameter("menuId", entity.getId().getMenuId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}