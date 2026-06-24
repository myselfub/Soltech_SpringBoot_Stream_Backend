package kr.co.soltech.groupware.utils;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import kr.co.soltech.groupware.cmmncd.application.dto.CmmnCdSrchQuery;
import kr.co.soltech.groupware.cmmncd.application.service.CmmnCdQueryService;

@SpringBootTest
class ServiceTest {
	@Autowired
	private CmmnCdQueryService cmmnCdQueryService;

	@Test
	void test1() throws Exception {
		CmmnCdSrchQuery cmmnCdParamDTO = CmmnCdSrchQuery.builder().cmmnCdId("00040").build();
		System.out.println(cmmnCdQueryService.srchAtrzMapping(cmmnCdParamDTO));
	}
}