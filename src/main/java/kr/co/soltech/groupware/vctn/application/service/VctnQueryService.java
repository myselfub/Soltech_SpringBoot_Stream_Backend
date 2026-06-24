package kr.co.soltech.groupware.vctn.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.application.repository.VctnQueryRepository;
import kr.co.soltech.groupware.vctn.presentation.dto.VctnResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴가 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VctnQueryService {
	/***
	 * 휴가 Query 레포지토리 인터페이스
	 */
	private final VctnQueryRepository vctnQueryRepository;

	/***
	 * 휴가 목록 조회
	 * 
	 * @param dto      휴가 목록 조회 조건 ({@link VctnSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 휴가 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	public Page<VctnResponse> srchVctn(VctnSrchQuery dto, Pageable pageable) throws Exception {
		Page<VctnResponse> result = vctnQueryRepository.srchVctn(dto, pageable);
		result.stream().forEach(VctnResponse::serialize);

		return result;
	}

	/***
	 * 휴가 상세 조회
	 * 
	 * @param dto 휴가 상세 조회 조건 ({@link VctnFindQuery})
	 * @return 휴가 상세 ({@link VctnResponse})
	 * @throws Exception
	 */
	public VctnResponse findVctn(VctnFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}
		VctnResponse result = vctnQueryRepository.findVctn(dto);
		result.serialize();

		return result;
	}

	/***
	 * 휴가 정보 목록 조회
	 * 
	 * @param dto      휴가 목록 조회 조건 ({@link VctnSrchQuery})
	 * @param pageable 페이징 정보
	 * @return 휴가 목록 ({@link VctnResponse})
	 * @throws Exception
	 */
	public Page<VctnResponse> srchVctnInfo(VctnSrchQuery dto, Pageable pageable) throws Exception {
		Page<VctnResponse> result = vctnQueryRepository.srchVctnInfo(dto, pageable);
		result.stream().forEach(VctnResponse::serialize);

		return result;
	}
}