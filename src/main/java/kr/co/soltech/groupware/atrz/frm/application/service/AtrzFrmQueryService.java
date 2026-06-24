package kr.co.soltech.groupware.atrz.frm.application.service;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmFindQuery;
import kr.co.soltech.groupware.atrz.frm.application.dto.AtrzFrmSrchQuery;
import kr.co.soltech.groupware.atrz.frm.application.repository.AtrzFrmQueryRepository;
import kr.co.soltech.groupware.atrz.frm.presentation.dto.AtrzFrmResponse;
import kr.co.soltech.groupware.global.model.CustomExceptionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 양식 어플리케이션 Query 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AtrzFrmQueryService {
	/***
	 * 결재 양식 Query 레포지토리 인터페이스
	 */
	private final AtrzFrmQueryRepository atrzFrmQueryRepository;

	/***
	 * 결재 양식 목록 조회
	 * 
	 * @param dto      : 결재 양식 목록 조회 Query DTO 레코드
	 * @param pageable : 페이징 정보
	 * @return 결재 양식 목록
	 * @throws Exception
	 */
	public Slice<AtrzFrmResponse> srchAtrzFrm(AtrzFrmSrchQuery dto, Pageable pageable) throws Exception {
		Slice<AtrzFrmResponse> result = atrzFrmQueryRepository.srchAtrzFrm(dto, pageable);
		result.stream().forEach(AtrzFrmResponse::serialize);

		return result;
	}

	/***
	 * 결재 양식 상세 조회
	 * 
	 * @param dto : 결재 양식 상세 조회 Query DTO 레코드
	 * @return 결재 양식 상세
	 * @throws Exception
	 */
	public AtrzFrmResponse findAtrzFrm(AtrzFrmFindQuery dto) throws Exception {
		if (dto == null || dto.isInvalid()) {
			throw CustomExceptionDTO.of("ERROR_0001", HttpStatus.BAD_REQUEST.value(),
					new BadRequestException("Validation Error"));
		}

		AtrzFrmResponse result = atrzFrmQueryRepository.findAtrzFrm(dto);
		result.serialize();

		return result;
	}
}