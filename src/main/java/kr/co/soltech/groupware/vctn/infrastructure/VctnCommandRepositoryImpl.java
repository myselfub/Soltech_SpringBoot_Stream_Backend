package kr.co.soltech.groupware.vctn.infrastructure;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import kr.co.soltech.groupware.vctn.domain.repository.VctnCommandRepository;
import kr.co.soltech.groupware.vctn.infrastructure.persistence.VctnJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/***
 * 휴가 Command 레포지토리 인터페이스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@Primary
class VctnCommandRepositoryImpl implements VctnCommandRepository {
	/***
	 * 휴가 JPA 통합 레파지토리 인터페이스
	 */
	private final VctnJpaRepository vctnJpaRepository;

	/***
	 * 휴가 등록/수정
	 */
	@Override
	public int upsertVctn(VctnEntity entity) throws Exception {
		return vctnJpaRepository.upsertVctn(entity);
	}

	/***
	 * 다중 휴가 등록/수정
	 */
	public int upsertAllVctn(List<VctnEntity> entityList) throws Exception {
		return vctnJpaRepository.upsertAllVctn(entityList);
	}

	/***
	 * 휴가 삭제
	 */
	@Override
	public int delVctn(VctnEntity entity) throws Exception {
		return vctnJpaRepository.delVctn(entity);
	}
}