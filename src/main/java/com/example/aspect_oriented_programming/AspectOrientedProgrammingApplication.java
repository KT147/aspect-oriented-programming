package com.example.aspect_oriented_programming;

import com.example.aspect_oriented_programming.dao.AccountDAO;
import com.example.aspect_oriented_programming.dao.MembershipDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AspectOrientedProgrammingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AspectOrientedProgrammingApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDAO accountDao, MembershipDAO membershipDAO) {
		return runner -> {
			demoTheBeforeAdvice(accountDao, membershipDAO);
		};
	}

	private void demoTheBeforeAdvice(AccountDAO accountDao, MembershipDAO membershipDAO) {
		accountDao.addAccount(new Account("ss", "ss"), true);
		accountDao.doWork();
		accountDao.setName("foobar");
		accountDao.setServiceCode("silver");
		String name = accountDao.getName();
		String code = accountDao.getServiceCode();
		membershipDAO.addMember();
		membershipDAO.goToSleep();
	}

}
