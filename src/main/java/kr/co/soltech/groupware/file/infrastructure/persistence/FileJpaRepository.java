package kr.co.soltech.groupware.file.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.soltech.groupware.file.domain.model.FileEntity;

/***
 * 파일 JPA 통합 레파지토리 인터페이스
 */
@Repository
public interface FileJpaRepository
		extends JpaRepository<FileEntity, String>, CustomFileJpaQueryRepository, CustomFileJpaCommandRepository {
}