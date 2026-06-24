package kr.co.soltech.groupware.global.model;

import java.io.Serializable;

public interface BaseSerializer extends Serializable {
	/***
	 * 직렬화(직렬화)
	 */
	public void serialize();

	/***
	 * 역직렬화(역직렬화)
	 */
	public void deserialize();
}