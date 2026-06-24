package kr.co.soltech.groupware.vctn.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.vctn.application.dto.VctnDelCommand;
import kr.co.soltech.groupware.vctn.application.dto.VctnFindQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnSrchQuery;
import kr.co.soltech.groupware.vctn.application.dto.VctnUpsertCommand;
import kr.co.soltech.groupware.vctn.domain.model.VctnEntity;
import kr.co.soltech.groupware.vctn.domain.model.VctnId;

/***
 * 휴가 매퍼 클래스
 */
@Component
public class VctnMapper {
	/***
	 * {@link VctnSrchQuery} to {@link VctnEntity}
	 * 
	 * @param dto 휴가 목록 조회 Query DTO ({@link VctnSrchQuery})
	 * @return 휴가 엔티티 ({@link VctnEntity})
	 */
	public VctnEntity of(VctnSrchQuery dto) {
		return VctnEntity.builder().id(new VctnId(dto.vctnUserId(), dto.vctnSeCd(), dto.vctnBgngYmd())).build();
	}

	/***
	 * {@link VctnFindQuery} to {@link VctnEntity}
	 * 
	 * @param dto 휴가 상세 조회 Query DTO ({@link VctnFindQuery})
	 * @return 휴가 엔티티 ({@link VctnEntity})
	 */
	public VctnEntity of(VctnFindQuery dto) {
		return VctnEntity.builder().id(new VctnId(dto.vctnUserId(), dto.vctnSeCd(), dto.vctnBgngYmd())).build();
	}

	/***
	 * {@link VctnUpsertCommand} to {@link VctnEntity}
	 * 
	 * @param dto 휴가 등록/수정 Command DTO ({@link VctnUpsertCommand})
	 * @return 휴가 엔티티 ({@link VctnEntity})
	 */
	public VctnEntity of(VctnUpsertCommand dto) {
		return VctnEntity.builder().id(new VctnId(dto.vctnUserId(), dto.vctnSeCd(), dto.vctnBgngYmd()))
				.vctnEndYmd(dto.vctnEndYmd()).vctnUseCnt(dto.vctnUseCnt()).atrzDocNo(dto.atrzDocNo()).build();
	}

	/***
	 * {@link VctnDelCommand} to {@link VctnEntity}
	 * 
	 * @param dto 휴가 삭제 Command DTO ({@link VctnDelCommand})
	 * @return 휴가 엔티티 ({@link VctnEntity})
	 */
	public VctnEntity of(VctnDelCommand dto) {
		return VctnEntity.builder().id(new VctnId(dto.vctnUserId(), dto.vctnSeCd(), dto.vctnBgngYmd())).build();
	}
}