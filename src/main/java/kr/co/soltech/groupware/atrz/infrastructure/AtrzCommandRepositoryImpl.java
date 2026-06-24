package kr.co.soltech.groupware.atrz.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.application.dto.AtrzUpdtSttsCommand;
import kr.co.soltech.groupware.atrz.domain.model.AtrzEntity;
import kr.co.soltech.groupware.atrz.domain.repository.AtrzCommandRepository;
import kr.co.soltech.groupware.atrz.infrastructure.persistence.AtrzJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzCommandRepositoryImpl implements AtrzCommandRepository {
	/***
	 * 결재 JPA 레파지토리
	 */
	private final AtrzJpaRepository atrzJpaRepository;

	/***
	 * 결재 등록/수정
	 */
	@Override
	public int upsertAtrz(AtrzEntity entity) throws Exception {
		return atrzJpaRepository.upsertAtrz(entity);
	}

	/***
	 * 결재 삭제
	 */
	@Override
	public int delAtrz(AtrzEntity entity) throws Exception {
		return atrzJpaRepository.delAtrz(entity);
	}

	/***
	 * 결재 상태 수정
	 */
	@Override
	public int updtAtrzStts(AtrzUpdtSttsCommand dto, String fieldsKey) throws Exception {
		return atrzJpaRepository.updtAtrzStts(dto, fieldsKey);
	}
}