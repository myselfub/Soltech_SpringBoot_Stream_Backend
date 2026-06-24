package kr.co.soltech.groupware;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GroupwareBackApplication {

	public static void main(String[] args) {
		/* 기본 타임존 설정 */
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Seoul"));
		SpringApplication.run(GroupwareBackApplication.class, args);
	}

}
