package kr.co.soltech.groupware.atrz.frm.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.frm.domain.model.AtrzFrmEntity;
import kr.co.soltech.groupware.atrz.frm.domain.repository.AtrzFrmCommandRepository;
import kr.co.soltech.groupware.atrz.frm.infrastructure.persistence.AtrzFrmJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 양식 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzFrmCommandRepositoryImpl implements AtrzFrmCommandRepository {
	/***
	 * 결재 양식 JPA 레파지토리
	 */
	private final AtrzFrmJpaRepository atrzFrmJpaRepository;

	/***
	 * 결재 양식 등록/수정
	 */
	@Override
	public int upsertAtrzFrm(AtrzFrmEntity entity) throws Exception {
		return atrzFrmJpaRepository.upsertAtrzFrm(entity);
	}

	/***
	 * 결재 양식 삭제
	 */
	@Override
	public int delAtrzFrm(AtrzFrmEntity entity) throws Exception {
		return atrzFrmJpaRepository.delAtrzFrm(entity);
	}
}