package kr.co.soltech.groupware.global.repository;

import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import kr.co.soltech.groupware.atdc.application.dto.AtdcSrchQuery;
import kr.co.soltech.groupware.atrz.application.dto.AtrzSrchQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.opnn.application.dto.AtrzOpnnSrchQuery;
import kr.co.soltech.groupware.authrt.application.dto.AuthrtSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncdclsf.application.dto.CmmnCdClsfSrchQuery;
import kr.co.soltech.groupware.file.application.dto.FileSrchQuery;
import kr.co.soltech.groupware.hldy.application.dto.HldySrchQuery;
import kr.co.soltech.groupware.menu.application.dto.MenuSrchQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.schdl.application.dto.SchdlSrchQuery;
import kr.co.soltech.groupware.user.application.dto.UserSrchQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;

/***
 * 페이징 개수 커스텀 레파지토리 인터페이스 (self-invocation 문제로 새로운 인터페이스 정의)
 */
public interface CustomCntRepository {
	/***
	 * 근태 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtdcCnt(TypedQuery<Long> countTypedQuery, AtdcSrchQuery dto) throws Exception;

	/***
	 * 근태 정보 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtdcInfoCnt(TypedQuery<Long> countTypedQuery, AtdcSrchQuery dto) throws Exception;

	/***
	 * 결재 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countQuery : 작성된 쿼리
	 * @param dto        : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtrzCnt(Query countQuery, AtrzSrchQuery dto) throws Exception;

	/***
	 * 결재 완료 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countQuery : 작성된 쿼리
	 * @param dto        : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtrzCmptnCnt(Query countQuery, AtrzSrchQuery dto) throws Exception;

	/***
	 * 결재 미완료 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countQuery : 작성된 쿼리
	 * @param dto        : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtrzUnCmptnCnt(Query countQuery, AtrzSrchQuery dto) throws Exception;

	/***
	 * 결재 양식 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtrzFrmCnt(TypedQuery<Long> countTypedQuery, AtrzFrmSrchQuery dto) throws Exception;

	/***
	 * 결재 의견 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAtrzOpnnCnt(TypedQuery<Long> countTypedQuery, AtrzOpnnSrchQuery dto) throws Exception;

	/***
	 * 권한 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getAuthrtCnt(TypedQuery<Long> countTypedQuery, AuthrtSrchQuery dto) throws Exception;

	/***
	 * 공통코드 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getCmmnCdCnt(TypedQuery<Long> countTypedQuery, CmmnCdSrchQuery dto) throws Exception;

	/***
	 * 공통코드 분류 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getCmmnCdClsfCnt(TypedQuery<Long> countTypedQuery, CmmnCdClsfSrchQuery dto) throws Exception;

	/***
	 * 파일 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getFileCnt(TypedQuery<Long> countTypedQuery, FileSrchQuery dto) throws Exception;

	/***
	 * 휴일 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getHldyCnt(TypedQuery<Long> countTypedQuery, HldySrchQuery dto) throws Exception;

	/***
	 * 메뉴 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getMenuCnt(TypedQuery<Long> countTypedQuery, MenuSrchQuery dto) throws Exception;

	/***
	 * 메세지 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getMsgCnt(TypedQuery<Long> countTypedQuery, MsgSrchQuery dto) throws Exception;

	/***
	 * 일정 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getSchdlCnt(TypedQuery<Long> countTypedQuery, SchdlSrchQuery dto) throws Exception;

	/***
	 * 사용자 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countTypedQuery : 작성된 쿼리
	 * @param dto             : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getUserCnt(TypedQuery<Long> countTypedQuery, UserSrchQuery dto) throws Exception;

	/***
	 * 휴가 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countQuery : 작성된 쿼리
	 * @param dto        : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getVctnCnt(Query countQuery, VctnSrchQuery dto) throws Exception;

	/***
	 * 휴가 정보 목록 페이징 처리 전체 로우수 조회
	 * 
	 * @param countQuery : 작성된 쿼리
	 * @param dto        : 캐싱 키로 쓸 DTO
	 * @return 로우수
	 * @throws Exception
	 */
	public long getVctnInfoCnt(Query countQuery, VctnSrchQuery dto) throws Exception;
}