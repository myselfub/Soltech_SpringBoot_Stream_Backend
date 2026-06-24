package kr.co.soltech.groupware.menu.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.menu.domain.model.MenuEntity;
import lombok.RequiredArgsConstructor;

/***
 * 메뉴 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomMenuJpaCommandRepositoryImpl implements CustomMenuJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 메뉴 등록/수정
	 */
	@Override
	public int upsertMenu(MenuEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					menu_table target_tbl
				USING (
					SELECT
						:menuId AS menu_id,
						:menuNm AS menu_nm,
						:menuExpln AS menu_expln,
						:menuUrl AS menu_url,
						:upMenuId AS up_menu_id,
						:menuDpth AS menu_dpth,
						:menuApiYn AS menu_api_yn,
						:menuPopupYn AS menu_popup_yn,
						:menuUserDfnVl AS menu_user_dfn_vl,
						:menuBgngYmd AS menu_bgng_ymd,
						:menuEndYmd AS menu_end_ymd,
						:menuSn AS menu_sn,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.menu_id = source_tbl.menu_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					menu_nm = source_tbl.menu_nm,
					menu_expln = source_tbl.menu_expln,
					menu_url = source_tbl.menu_url,
					up_menu_id = source_tbl.up_menu_id,
					menu_dpth = source_tbl.menu_dpth,
					menu_api_yn = source_tbl.menu_api_yn,
					menu_popup_yn = source_tbl.menu_popup_yn,
					menu_user_dfn_vl = source_tbl.menu_user_dfn_vl,
					menu_bgng_ymd = source_tbl.menu_bgng_ymd,
					menu_end_ymd = source_tbl.menu_end_ymd,
					menu_sn = source_tbl.menu_sn,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					menu_id,
					menu_nm,
					menu_expln,
					menu_url,
					up_menu_id,
					menu_dpth,
					menu_api_yn,
					menu_popup_yn,
					menu_user_dfn_vl,
					menu_bgng_ymd,
					menu_end_ymd,
					menu_sn,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.menu_id,
					source_tbl.menu_nm,
					source_tbl.menu_expln,
					source_tbl.menu_url,
					source_tbl.up_menu_id,
					source_tbl.menu_dpth,
					source_tbl.menu_api_yn,
					source_tbl.menu_popup_yn,
					source_tbl.menu_user_dfn_vl,
					source_tbl.menu_bgng_ymd,
					source_tbl.menu_end_ymd,
					source_tbl.menu_sn,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("menuId", entity.getMenuId()).setParameter("menuNm", entity.getMenuNm())
				.setParameter("menuExpln", entity.getMenuExpln()).setParameter("menuUrl", entity.getMenuUrl())
				.setParameter("upMenuId", entity.getUpMenuId()).setParameter("menuDpth", entity.getMenuDpth())
				.setParameter("menuApiYn", entity.getMenuApiYn()).setParameter("menuPopupYn", entity.getMenuPopupYn())
				.setParameter("menuUserDfnVl", entity.getMenuUserDfnVl())
				.setParameter("menuBgngYmd", entity.getMenuBgngYmd()).setParameter("menuEndYmd", entity.getMenuEndYmd())
				.setParameter("menuSn", entity.getMenuSn()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 메뉴 등록/수정
	 */
	@Override
	public int upsertAllMenu(List<MenuEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<MenuEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						menu_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":menuId").append(batchIdx).append(" AS menu_id, \r\n");
				queryStr.append(":menuNm").append(batchIdx).append(" AS menu_nm, \r\n");
				queryStr.append(":menuExpln").append(batchIdx).append(" AS menu_expln, \r\n");
				queryStr.append(":menuUrl").append(batchIdx).append(" AS menu_url, \r\n");
				queryStr.append(":upMenuId").append(batchIdx).append(" AS up_menu_id, \r\n");
				queryStr.append(":menuDpth").append(batchIdx).append(" AS menu_dpth, \r\n");
				queryStr.append(":menuApiYn").append(batchIdx).append(" AS menu_api_yn, \r\n");
				queryStr.append(":menuPopupYn").append(batchIdx).append(" AS menu_popup_yn, \r\n");
				queryStr.append(":menuUserDfnVl").append(batchIdx).append(" AS menu_user_dfn_vl, \r\n");
				queryStr.append(":menuBgngYmd").append(batchIdx).append(" AS menu_bgng_ymd, \r\n");
				queryStr.append(":menuEndYmd").append(batchIdx).append(" AS menu_end_ymd, \r\n");
				queryStr.append(":menuSn").append(batchIdx).append(" AS menu_sn, \r\n");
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
						target_tbl.menu_id = source_tbl.menu_id
					)
					WHEN MATCHED THEN
					UPDATE SET
						menu_nm = source_tbl.menu_nm,
						menu_expln = source_tbl.menu_expln,
						menu_url = source_tbl.menu_url,
						up_menu_id = source_tbl.up_menu_id,
						menu_dpth = source_tbl.menu_dpth,
						menu_api_yn = source_tbl.menu_api_yn,
						menu_popup_yn = source_tbl.menu_popup_yn,
						menu_user_dfn_vl = source_tbl.menu_user_dfn_vl,
						menu_bgng_ymd = source_tbl.menu_bgng_ymd,
						menu_end_ymd = source_tbl.menu_end_ymd,
						menu_sn = source_tbl.menu_sn,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						menu_id,
						menu_nm,
						menu_expln,
						menu_url,
						up_menu_id,
						menu_dpth,
						menu_api_yn,
						menu_popup_yn,
						menu_user_dfn_vl,
						menu_bgng_ymd,
						menu_end_ymd,
						menu_sn,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.menu_id,
						source_tbl.menu_nm,
						source_tbl.menu_expln,
						source_tbl.menu_url,
						source_tbl.up_menu_id,
						source_tbl.menu_dpth,
						source_tbl.menu_api_yn,
						source_tbl.menu_popup_yn,
						source_tbl.menu_user_dfn_vl,
						source_tbl.menu_bgng_ymd,
						source_tbl.menu_end_ymd,
						source_tbl.menu_sn,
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
				MenuEntity entity = entitySubList.get(batchIdx);

				query.setParameter("menuId" + batchIdx, entity.getMenuId())
						.setParameter("menuNm" + batchIdx, entity.getMenuNm())
						.setParameter("menuExpln" + batchIdx, entity.getMenuExpln())
						.setParameter("menuUrl" + batchIdx, entity.getMenuUrl())
						.setParameter("upMenuId" + batchIdx, entity.getUpMenuId())
						.setParameter("menuDpth" + batchIdx, entity.getMenuDpth())
						.setParameter("menuApiYn" + batchIdx, entity.getMenuApiYn())
						.setParameter("menuPopupYn" + batchIdx, entity.getMenuPopupYn())
						.setParameter("menuUserDfnVl" + batchIdx, entity.getMenuUserDfnVl())
						.setParameter("menuBgngYmd" + batchIdx, entity.getMenuBgngYmd())
						.setParameter("menuEndYmd" + batchIdx, entity.getMenuSn())
						.setParameter("menuSn" + batchIdx, entity.getMenuEndYmd())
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
	 * 메뉴 삭제
	 */
	@Override
	public int delMenu(MenuEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					MENU_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND menuId = :menuId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("menuId", entity.getMenuId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}