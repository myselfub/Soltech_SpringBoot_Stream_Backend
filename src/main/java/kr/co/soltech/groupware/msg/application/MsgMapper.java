package kr.co.soltech.groupware.msg.application;

import org.springframework.stereotype.Component;

import kr.co.soltech.groupware.common.util.SoltechUtils;
import kr.co.soltech.groupware.msg.application.dto.MsgDelCommand;
import kr.co.soltech.groupware.msg.application.dto.MsgFindQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgSrchQuery;
import kr.co.soltech.groupware.msg.application.dto.MsgUpsertCommand;
import kr.co.soltech.groupware.msg.domain.model.MsgEntity;
import kr.co.soltech.groupware.msg.domain.model.MsgId;
import kr.co.soltech.groupware.msg.presentation.dto.MsgResponse;

/***
 * 메세지 매퍼 클래스
 */
@Component
public class MsgMapper {
	/***
	 * {@link MsgSrchQuery} to {@link MsgEntity}
	 * 
	 * @param dto : 메세지 목록 조회 Query DTO 레코드
	 * @return 메세지 엔티티 클래스
	 */
	public MsgEntity of(MsgSrchQuery dto) {
		return MsgEntity.builder().id(new MsgId(dto.msgLang(), dto.msgClsf(), dto.msgCd())).msgNm(dto.msgNm()).build();
	}

	/***
	 * {@link MsgFindQuery} to {@link MsgEntity}
	 * 
	 * @param dto : 메세지 상세 조회 Query DTO 레코드
	 * @return 메세지 엔티티 클래스
	 */
	public MsgEntity of(MsgFindQuery dto) {
		return MsgEntity.builder().id(new MsgId(dto.msgLang(), dto.msgClsf(), dto.msgCd())).build();
	}

	/***
	 * {@link MsgUpsertCommand} to {@link MsgEntity}
	 * 
	 * @param dto : 메세지 등록/수정 Command DTO 레코드
	 * @return 메세지 엔티티 클래스
	 */
	public MsgEntity of(MsgUpsertCommand dto) {
		return MsgEntity.builder().id(new MsgId(dto.msgLang(), dto.msgClsf(), dto.msgCd())).msgNm(dto.msgNm())
				.msgCn(dto.msgCn()).msgUserDfnVl1(dto.msgUserDfnVl1()).msgUserDfnVl2(dto.msgUserDfnVl2())
				.msgUserDfnVl3(dto.msgUserDfnVl3()).msgUserDfnVl4(dto.msgUserDfnVl4()).build();
	}

	/***
	 * {@link MsgDelCommand} to {@link MsgEntity}
	 * 
	 * @param dto : 메세지 삭제 Command DTO 레코드
	 * @return 메세지 엔티티 클래스
	 */
	public MsgEntity of(MsgDelCommand dto) {
		return MsgEntity.builder().id(new MsgId(dto.msgLang(), dto.msgClsf(), dto.msgCd())).build();
	}

	/***
	 * {@link MsgEntity} to {@link MsgResponse}
	 * 
	 * @param entity : 메세지 엔티티 클래스
	 * @return 메세지 응답 DTO 클래스
	 */
	public MsgResponse to(MsgEntity entity) {
		return MsgResponse.builder().msgLang(entity.getId().getMsgLang()).msgClsf(entity.getId().getMsgClsf())
				.msgCd(entity.getId().getMsgCd()).msgNm(entity.getMsgNm()).msgCn(entity.getMsgCn())
				.msgUserDfnVl1(entity.getMsgUserDfnVl1()).msgUserDfnVl2(entity.getMsgUserDfnVl2())
				.msgUserDfnVl3(entity.getMsgUserDfnVl3()).msgUserDfnVl4(entity.getMsgUserDfnVl4())
				.useYn(entity.getUseYn().toString()).regDt(SoltechUtils.dateTimeToString(entity.getRegDt(), ""))
				.rgtrId(entity.getRgtrId()).mdfrId(entity.getMdfrId())
				.mdfcnDt(SoltechUtils.dateTimeToString(entity.getMdfcnDt(), "")).build();
	}
}