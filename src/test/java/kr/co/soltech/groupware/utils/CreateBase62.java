package kr.co.soltech.groupware.utils;

import org.junit.jupiter.api.Test;

import kr.co.soltech.groupware.common.util.SoltechUtils;

public class CreateBase62 {
	@Test
	public void createBase62() {
		long longData = System.currentTimeMillis();
		String base62 = createBase62Logic(longData);
		System.out.println(base62);
		System.out.println(createBase62Logic(longData + 1));
	}

	private String createBase62Logic(long longData) {
		String hexData = Long.toHexString(longData);
		String base62 = null;
		try {
			base62 = SoltechUtils.base62Encode(hexData);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return base62;
	}
}