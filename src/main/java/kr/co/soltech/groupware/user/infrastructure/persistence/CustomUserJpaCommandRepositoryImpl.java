package kr.co.soltech.groupware.user.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.user.domain.model.UserEntity;
import lombok.RequiredArgsConstructor;

/***
 * 사용자 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomUserJpaCommandRepositoryImpl implements CustomUserJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 사용자 등록/수정
	 */
	@Override
	public int upsertUser(UserEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					user_table target_tbl
				USING (
					SELECT
						:userId AS user_id,
						:userPw AS user_pw,
						:userEmpNo AS user_emp_no,
						:userNm AS user_nm,
						:userHpNo AS user_hp_no,
						:userEml AS user_eml,
						:userAddr AS user_addr,
						:userBrthYmd AS user_brth_ymd,
						:userPhotoFilePath AS user_photo_file_path,
						:userJncmpYmd AS user_jncmp_ymd,
						:userOfcTelno AS user_ofc_telno,
						:userAtdcId AS user_atdc_id,
						:userDeptSeCd AS user_dept_se_cd,
						:userJbgdSeCd AS user_jbgd_se_cd,
						:userAuthrtSeCd AS user_authrt_se_cd,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.user_id = source_tbl.user_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					user_pw = source_tbl.user_pw,
					user_emp_no = source_tbl.user_emp_no,
					user_nm = source_tbl.user_nm,
					user_hp_no = source_tbl.user_hp_no,
					user_eml = source_tbl.user_eml,
					user_addr = source_tbl.user_addr,
					user_brth_ymd = source_tbl.user_brth_ymd,
					user_photo_file_path = source_tbl.user_photo_file_path,
					user_jncmp_ymd = source_tbl.user_jncmp_ymd,
					user_ofc_telno = source_tbl.user_ofc_telno,
					user_atdc_id = source_tbl.user_atdc_id,
					user_dept_se_cd = source_tbl.user_dept_se_cd,
					user_jbgd_se_cd = source_tbl.user_jbgd_se_cd,
					user_authrt_se_cd = source_tbl.user_authrt_se_cd,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					user_id,
					user_pw,
					user_emp_no,
					user_nm,
					user_hp_no,
					user_eml,
					user_addr,
					user_brth_ymd,
					user_photo_file_path,
					user_jncmp_ymd,
					user_ofc_telno,
					user_atdc_id,
					user_dept_se_cd,
					user_jbgd_se_cd,
					user_authrt_se_cd,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.user_id,
					source_tbl.user_pw,
					source_tbl.user_emp_no,
					source_tbl.user_nm,
					source_tbl.user_hp_no,
					source_tbl.user_eml,
					source_tbl.user_addr,
					source_tbl.user_brth_ymd,
					source_tbl.user_photo_file_path,
					source_tbl.user_jncmp_ymd,
					source_tbl.user_ofc_telno,
					source_tbl.user_atdc_id,
					source_tbl.user_dept_se_cd,
					source_tbl.user_jbgd_se_cd,
					source_tbl.user_authrt_se_cd,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("userId", entity.getUserId()).setParameter("userPw", entity.getUserPw())
				.setParameter("userEmpNo", entity.getUserEmpNo()).setParameter("userNm", entity.getUserNm())
				.setParameter("userHpNo", entity.getUserHpNo()).setParameter("userEml", entity.getUserEml())
				.setParameter("userAddr", entity.getUserAddr()).setParameter("userBrthYmd", entity.getUserBrthYmd())
				.setParameter("userPhotoFilePath", entity.getUserPhotoFilePath())
				.setParameter("userJncmpYmd", entity.getUserJncmpYmd())
				.setParameter("userOfcTelno", entity.getUserOfcTelno())
				.setParameter("userAtdcId", entity.getUserAtdcId())
				.setParameter("userDeptSeCd", entity.getUserDeptSeCd())
				.setParameter("userJbgdSeCd", entity.getUserJbgdSeCd())
				.setParameter("userAuthrtSeCd", entity.getUserAuthrtSeCd()).setParameter("useYn", entity.getUseYn())
				.setParameter("regDt", entity.getRegDt()).setParameter("rgtrId", entity.getRgtrId())
				.setParameter("mdfcnDt", entity.getMdfcnDt()).setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 사용자 등록/수정
	 */
	@Override
	public int upsertAllUser(List<UserEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<UserEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						user_table target_tbl
					USING (
						""");
			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":userId").append(batchIdx).append(" AS user_id, \r\n");
				queryStr.append(":userPw").append(batchIdx).append(" AS user_pw, \r\n");
				queryStr.append(":userEmpNo").append(batchIdx).append(" AS user_emp_no, \r\n");
				queryStr.append(":userNm").append(batchIdx).append(" AS user_nm, \r\n");
				queryStr.append(":userHpNo").append(batchIdx).append(" AS user_hp_no, \r\n");
				queryStr.append(":userEml").append(batchIdx).append(" AS user_eml, \r\n");
				queryStr.append(":userAddr").append(batchIdx).append(" AS user_addr, \r\n");
				queryStr.append(":userBrthYmd").append(batchIdx).append(" AS user_brth_ymd, \r\n");
				queryStr.append(":userPhotoFilePath").append(batchIdx).append(" AS user_photo_file_path, \r\n");
				queryStr.append(":userJncmpYmd").append(batchIdx).append(" AS user_jncmp_ymd, \r\n");
				queryStr.append(":userOfcTelno").append(batchIdx).append(" AS user_ofc_telno, \r\n");
				queryStr.append(":userAtdcId").append(batchIdx).append(" AS user_atdc_id, \r\n");
				queryStr.append(":userDeptSeCd").append(batchIdx).append(" AS user_dept_se_cd, \r\n");
				queryStr.append(":userJbgdSeCd").append(batchIdx).append(" AS user_jbgd_se_cd, \r\n");
				queryStr.append(":userAuthrtSeCd").append(batchIdx).append(" AS user_authrt_se_cd, \r\n");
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
						target_tbl.user_id = source_tbl.user_id
					)
					WHEN MATCHED THEN
					UPDATE SET
						user_pw = source_tbl.user_pw,
						user_emp_no = source_tbl.user_emp_no,
						user_nm = source_tbl.user_nm,
						user_hp_no = source_tbl.user_hp_no,
						user_eml = source_tbl.user_eml,
						user_addr = source_tbl.user_addr,
						user_brth_ymd = source_tbl.user_brth_ymd,
						user_photo_file_path = source_tbl.user_photo_file_path,
						user_jncmp_ymd = source_tbl.user_jncmp_ymd,
						user_ofc_telno = source_tbl.user_ofc_telno,
						user_atdc_id = source_tbl.user_atdc_id,
						user_dept_se_cd = source_tbl.user_dept_se_cd,
						user_jbgd_se_cd = source_tbl.user_jbgd_se_cd,
						user_authrt_se_cd = source_tbl.user_authrt_se_cd,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						user_id,
						user_pw,
						user_emp_no,
						user_nm,
						user_hp_no,
						user_eml,
						user_addr,
						user_brth_ymd,
						user_photo_file_path,
						user_jncmp_ymd,
						user_ofc_telno,
						user_atdc_id,
						user_dept_se_cd,
						user_jbgd_se_cd,
						user_authrt_se_cd,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.user_id,
						source_tbl.user_pw,
						source_tbl.user_emp_no,
						source_tbl.user_nm,
						source_tbl.user_hp_no,
						source_tbl.user_eml,
						source_tbl.user_addr,
						source_tbl.user_brth_ymd,
						source_tbl.user_photo_file_path,
						source_tbl.user_jncmp_ymd,
						source_tbl.user_ofc_telno,
						source_tbl.user_atdc_id,
						source_tbl.user_dept_se_cd,
						source_tbl.user_jbgd_se_cd,
						source_tbl.user_authrt_se_cd,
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
				UserEntity entity = entitySubList.get(batchIdx);
				query.setParameter("userId" + batchIdx, entity.getUserId())
						.setParameter("userPw" + batchIdx, entity.getUserPw())
						.setParameter("userEmpNo" + batchIdx, entity.getUserEmpNo())
						.setParameter("userNm" + batchIdx, entity.getUserNm())
						.setParameter("userHpNo" + batchIdx, entity.getUserHpNo())
						.setParameter("userEml" + batchIdx, entity.getUserEml())
						.setParameter("userAddr" + batchIdx, entity.getUserAddr())
						.setParameter("userBrthYmd" + batchIdx, entity.getUserBrthYmd())
						.setParameter("userPhotoFilePath" + batchIdx, entity.getUserPhotoFilePath())
						.setParameter("userJncmpYmd" + batchIdx, entity.getUserJncmpYmd())
						.setParameter("userOfcTelno" + batchIdx, entity.getUserOfcTelno())
						.setParameter("userAtdcId" + batchIdx, entity.getUserAtdcId())
						.setParameter("userDeptSeCd" + batchIdx, entity.getUserDeptSeCd())
						.setParameter("userJbgdSeCd" + batchIdx, entity.getUserJbgdSeCd())
						.setParameter("userAuthrtSeCd" + batchIdx, entity.getUserAuthrtSeCd())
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
	 * 사용자 삭제
	 */
	@Override
	public int delUser(UserEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					USER_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND userId = :userId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("userId", entity.getUserId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}