package kr.co.soltech.groupware.file.infrastructure.persistence;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import kr.co.soltech.groupware.file.domain.model.FileEntity;
import lombok.RequiredArgsConstructor;

/***
 * 파일 커스텀 JPA Command 레파지토리 클래스
 */
@RequiredArgsConstructor
class CustomFileJpaCommandRepositoryImpl implements CustomFileJpaCommandRepository {
	/***
	 * JPA 엔티티 매니저
	 */
	@PersistenceContext
	private EntityManager entityManager;

	/***
	 * 파일 등록/수정
	 */
	@Override
	public int upsertFile(FileEntity entity) throws Exception {
		String queryStr = """
				MERGE INTO
					file_table target_tbl
				USING (
					SELECT
						:fileId AS file_id,
						:dmnClsfId AS dmn_clsf_id,
						:fileNm AS file_nm,
						:filePath AS file_path,
						:orgnflNm AS orgnfl_nm,
						:fileExtnNm AS file_extn_nm,
						:fileSz AS file_sz,
						:fileMimeType AS file_mime_type,
						:useYn AS use_yn,
						(:regDt)::timestamp AS reg_dt,
						:rgtrId AS rgtr_id,
						(:mdfcnDt)::timestamp AS mdfcn_dt,
						:mdfrId AS mdfr_id
				) source_tbl
				ON (
					target_tbl.file_id = source_tbl.file_id
				)
				WHEN MATCHED THEN
				UPDATE SET
					dmn_clsf_id = source_tbl.dmn_clsf_id,
					file_nm = source_tbl.file_nm,
					file_path = source_tbl.file_path,
					orgnfl_nm = source_tbl.orgnfl_nm,
					file_extn_nm = source_tbl.file_extn_nm,
					file_sz = source_tbl.file_sz,
					file_mime_type = source_tbl.file_mime_type,
					mdfcn_dt = source_tbl.mdfcn_dt,
					mdfr_id = source_tbl.mdfr_id
				WHEN NOT MATCHED THEN
				INSERT (
					file_id,
					dmn_clsf_id,
					file_nm,
					file_path,
					orgnfl_nm,
					file_extn_nm,
					file_sz,
					file_mime_type,
					use_yn,
					reg_dt,
					rgtr_id,
					mdfcn_dt,
					mdfr_id
				) VALUES (
					source_tbl.file_id,
					source_tbl.dmn_clsf_id,
					source_tbl.file_nm,
					source_tbl.file_path,
					source_tbl.orgnfl_nm,
					source_tbl.file_extn_nm,
					source_tbl.file_sz,
					source_tbl.file_mime_type,
					source_tbl.use_yn,
					source_tbl.reg_dt,
					source_tbl.rgtr_id,
					source_tbl.mdfcn_dt,
					source_tbl.mdfr_id
				)
				""";

		Query query = entityManager.createNativeQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("fileId", entity.getFileId()).setParameter("dmnClsfId", entity.getDmnClsfId())
				.setParameter("fileNm", entity.getFileNm()).setParameter("filePath", entity.getFilePath())
				.setParameter("orgnflNm", entity.getOrgnflNm()).setParameter("fileExtnNm", entity.getFileExtnNm())
				.setParameter("fileSz", entity.getFileSz()).setParameter("fileMimeType", entity.getFileMimeType())
				.setParameter("useYn", entity.getUseYn()).setParameter("regDt", entity.getRegDt())
				.setParameter("rgtrId", entity.getRgtrId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}

	/***
	 * 다중 파일 등록/수정
	 */
	@Override
	public int upsertAllFile(List<FileEntity> entityList) throws Exception {
		int updatedRows = 0;
		int batchSize = 50;

		for (int idx = 0; idx < entityList.size(); idx += batchSize) {
			int end = Math.min(idx + batchSize, entityList.size());
			List<FileEntity> entitySubList = entityList.subList(idx, end);

			StringBuilder queryStr = new StringBuilder("""
					MERGE INTO
						file_table target_tbl
					USING (
						""");

			for (int batchIdx = 0; batchIdx < entitySubList.size(); batchIdx++) {
				queryStr.append("SELECT \r\n");
				queryStr.append(":fileId").append(batchIdx).append(" AS file_id, \r\n");
				queryStr.append(":dmnClsfId").append(batchIdx).append(" AS dmn_clsf_id, \r\n");
				queryStr.append(":fileNm").append(batchIdx).append(" AS file_nm, \r\n");
				queryStr.append(":filePath").append(batchIdx).append(" AS file_path, \r\n");
				queryStr.append(":orgnflNm").append(batchIdx).append(" AS orgnfl_nm, \r\n");
				queryStr.append(":fileExtnNm").append(batchIdx).append(" AS file_extn_nm, \r\n");
				queryStr.append(":fileSz").append(batchIdx).append(" AS file_sz, \r\n");
				queryStr.append(":fileMimeType").append(batchIdx).append(" AS file_mime_type, \r\n");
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
						target_tbl.file_id = source_tbl.file_id
					)
					WHEN MATCHED THEN
					UPDATE SET
						dmn_clsf_id = source_tbl.dmn_clsf_id,
						file_nm = source_tbl.file_nm,
						file_path = source_tbl.file_path,
						orgnfl_nm = source_tbl.orgnfl_nm,
						file_extn_nm = source_tbl.file_extn_nm,
						file_sz = source_tbl.file_sz,
						file_mime_type = source_tbl.file_mime_type,
						mdfcn_dt = source_tbl.mdfcn_dt,
						mdfr_id = source_tbl.mdfr_id
					WHEN NOT MATCHED THEN
					INSERT (
						file_id,
						dmn_clsf_id,
						file_nm,
						file_path,
						orgnfl_nm,
						file_extn_nm,
						file_sz,
						file_mime_type,
						use_yn,
						reg_dt,
						rgtr_id,
						mdfcn_dt,
						mdfr_id
					) VALUES (
						source_tbl.file_id,
						source_tbl.dmn_clsf_id,
						source_tbl.file_nm,
						source_tbl.file_path,
						source_tbl.orgnfl_nm,
						source_tbl.file_extn_nm,
						source_tbl.file_sz,
						source_tbl.file_mime_type,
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
				FileEntity entity = entitySubList.get(batchIdx);
				query.setParameter("fileId" + batchIdx, entity.getFileId())
						.setParameter("dmnClsfId" + batchIdx, entity.getDmnClsfId())
						.setParameter("fileNm" + batchIdx, entity.getFileNm())
						.setParameter("filePath" + batchIdx, entity.getFilePath())
						.setParameter("orgnflNm" + batchIdx, entity.getOrgnflNm())
						.setParameter("fileExtnNm" + batchIdx, entity.getFileExtnNm())
						.setParameter("fileSz" + batchIdx, entity.getFileSz())
						.setParameter("fileMimeType" + batchIdx, entity.getFileMimeType())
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
	 * 파일 삭제
	 */
	@Override
	public int delFile(FileEntity entity) throws Exception {
		String queryStr = """
				UPDATE
					FILE_TABLE
				SET
					useYn = 'N',
					mdfcnDt = :mdfcnDt,
					mdfrId = :mdfrId
				WHERE
					useYn = 'Y'
					AND fileId = :fileId
				""";
		Query query = entityManager.createQuery(queryStr.stripIndent().replace("\t", " ").replace("\n", " "))
				.setParameter("fileId", entity.getFileId()).setParameter("mdfcnDt", entity.getMdfcnDt())
				.setParameter("mdfrId", entity.getMdfrId());

		return query.executeUpdate();
	}
}