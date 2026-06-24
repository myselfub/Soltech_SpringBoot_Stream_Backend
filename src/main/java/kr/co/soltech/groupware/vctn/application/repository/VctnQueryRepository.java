package kr.co.soltech.groupware.vctn.application.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnResponse;

/***
 * 휴가 Query 레포지토리 인터페이스
 */
public interface VctnQueryRepository {
	/***
	 * 휴가 목록 조회
	 * 
	 * @param dto      휴가 목록 조회 조건 ({@link VctnSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 휴가 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	public Page<VctnResponse> srchVctn(VctnSrchQuery dto, Pageable pageable) throws Exception;

	/***
	 * 휴가 상세 조회
	 * 
	 * @param dto 휴가 상세 조회 조건 ({@link VctnFindQuery})
	 * @return 휴가 상세 ({@link VctnResponse})
	 * @throws Exception
	 */
	public VctnResponse findVctn(VctnFindQuery dto) throws Exception;

	/***
	 * 휴가 정보 목록 조회
	 * 
	 * @param dto      휴가 목록 조회 조건 ({@link VctnSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 휴가 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	public Page<VctnResponse> srchVctnInfo(VctnSrchQuery dto, Pageable pageable) throws Exception;
}