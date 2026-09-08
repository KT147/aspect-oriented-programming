package com.example.aspect_oriented_programming;

import com.example.aspect_oriented_programming.dao.AccountDAO;
import com.example.aspect_oriented_programming.dao.MembershipDAO;
import com.example.aspect_oriented_programming.service.TrafficFortuneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AspectOrientedProgrammingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AspectOrientedProgrammingApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDAO accountDao, MembershipDAO membershipDAO, TrafficFortuneService trafficFortuneService) {
		return runner -> {
//			demoTheBeforeAdvice(accountDao, membershipDAO);
//			demoTheAfterReturningAdvice(accountDao);
//			demoTheAfterThrowingAdvice(accountDao);
//			demoTheAfterAdvice(accountDao);
//			demoTheAroundAdvice(trafficFortuneService);
//			demoTheAroundAdviceHandleException(trafficFortuneService);
			demoTheAroundAdviceRethrowException(trafficFortuneService);
		};
	}

	private void demoTheAroundAdviceRethrowException(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main Program: demoTheAroundAdviceRethrowException");
		System.out.println("Calling getFortune()");
		boolean tripWire = true;
		String data = trafficFortuneService.getFortune(tripWire);
		System.out.println("My fortune is: " + data);
		System.out.println("finished");
	}

	private void demoTheAroundAdviceHandleException(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main Program: demoTheAroundAdviceHandleException");
		System.out.println("Calling getFortune()");
		boolean tripWire = true;
		String data = trafficFortuneService.getFortune(tripWire);
		System.out.println("My fortune is: " + data);
		System.out.println("finished");
	}

	private void demoTheAroundAdvice(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main Program: demoTheAroundAdvice");
		System.out.println("Calling getFortune()");
		String data = trafficFortuneService.getFortune();
		System.out.println("My fortune is: " + data);
		System.out.println("finished");
	}

	private void demoTheAfterAdvice(AccountDAO accountDao) {
		List<Account> accounts = null;
		try {
			boolean tripWire = false;
			accounts = accountDao.findAccounts(tripWire);
		} catch (Exception ex) {
			System.out.println("Main program caught exception: " + ex);
		}
		System.out.println("Main program: demoTheAfterThrowingAdvice");
		System.out.println(accounts);
	}

	private void demoTheAfterThrowingAdvice(AccountDAO accountDao) {
		List<Account> accounts = null;
		try {
			boolean tripWire = true;
			accounts = accountDao.findAccounts(tripWire);
		} catch (Exception ex) {
			System.out.println("Main program caught exception: " + ex);
		}
		System.out.println("Main program: demoTheAfterThrowingAdvice");
		System.out.println(accounts);

	}

	private void demoTheAfterReturningAdvice(AccountDAO accountDao) {
		List<Account> accounts = accountDao.findAccounts();

		for (Account account : accounts) {
			System.out.println(account);
		}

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
