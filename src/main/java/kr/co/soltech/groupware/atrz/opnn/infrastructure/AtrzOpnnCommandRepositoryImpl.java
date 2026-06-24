package kr.co.soltech.groupware.atrz.opnn.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.atrz.opnn.domain.model.AtrzOpnnEntity;
import kr.co.soltech.groupware.atrz.opnn.domain.repository.AtrzOpnnCommandRepository;
import kr.co.soltech.groupware.atrz.opnn.infrastructure.persistence.AtrzOpnnJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 결재 의견 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
public class AtrzOpnnCommandRepositoryImpl implements AtrzOpnnCommandRepository {
	/***
	 * 결재 의견 JPA 레파지토리
	 */
	private final AtrzOpnnJpaRepository atrzOpnnJpaRepository;

	/***
	 * 결재 의견 등록/수정
	 */
	@Override
	public int upsertAtrzOpnn(AtrzOpnnEntity entity) throws Exception {
		return atrzOpnnJpaRepository.upsertAtrzOpnn(entity);
	}

	/***
	 * 결재 의견 삭제
	 */
	@Override
	public int delAtrzOpnn(AtrzOpnnEntity entity) throws Exception {
		return atrzOpnnJpaRepository.delAtrzOpnn(entity);
	}
}