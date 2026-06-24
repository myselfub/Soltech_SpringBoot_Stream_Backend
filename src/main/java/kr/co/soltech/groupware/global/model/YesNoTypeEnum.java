package kr.co.soltech.groupware.global.model;

import java.util.Arrays;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum YesNoTypeEnum {
	N, Y;

	/***
	 * 대소문자 구별X
	 * 
	 * @param value
	 * @return
	 */
	@JsonCreator
	public static YesNoTypeEnum from(String value) {
		return Arrays.stream(values()).filter(val -> val.name().equalsIgnoreCase(value)).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("must be Y or N"));
	}
}