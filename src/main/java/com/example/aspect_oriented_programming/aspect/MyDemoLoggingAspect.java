package com.example.aspect_oriented_programming.aspect;

import com.example.aspect_oriented_programming.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

	@Around("execution(* com.example.aspect_oriented_programming.service.*.getFortune(..))")
	public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
		String method = proceedingJoinPoint.getSignature().toShortString();
		System.out.println("Executing @Around on method: " + method);
//		long begin = System.currentTimeMillis();
		long begin = System.nanoTime();
		Object result = null;
		try {
			result = proceedingJoinPoint.proceed();
		} catch (Exception exc) {
			System.out.println(exc.getMessage());
			throw exc;
		}
//		long end = System.currentTimeMillis();
		long end = System.nanoTime();
		long duration = end - begin;
		System.out.println("Duration: " + duration+ " nanoseconds");
		return result;
	}

	@After("execution(* com.example.aspect_oriented_programming.dao.AccountDAO.findAccounts(..))")
	public void afterFinallyFindAccountsAdvice(JoinPoint joinPoint) {

		String method = joinPoint.getSignature().toShortString();
		System.out.println("Executing @After (finally) on method: " + method);
	}

	@AfterThrowing(
			pointcut = "execution(* com.example.aspect_oriented_programming.dao.AccountDAO.findAccounts(..))",
			throwing = "theExc"
	)
	public void afterThrowingFindAccountsAdvice(JoinPoint joinPoint, Throwable theExc) {
		String method = joinPoint.getSignature().toShortString();
		System.out.println("Executing @AfterThrowing on method: " + method);
		System.out.println("The exception is: " + theExc);
	}

	@AfterReturning(
			pointcut = "execution(* com.example.aspect_oriented_programming.dao.AccountDAO.findAccounts(..))",
			returning = "results"
	)
	public void afterReturningFindAccountsAdvice(JoinPoint joinPoint, List<Account> results) {
		String method = joinPoint.getSignature().toShortString();
		System.out.println("Executing @AfterReturning on method: " + method);
		System.out.println("result is : " + results);
		convertAccountNamesToUpperCase(results);
		System.out.println("result is : " + results);
	}

	private void convertAccountNamesToUpperCase(List<Account> results) {
		for (Account account : results) {
			String theUpperName = account.getName().toUpperCase();
			account.setName(theUpperName);
		}
	}


	@Before("com.example.aspect_oriented_programming.aspect.LuvAopExpressions.forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAdvice(JoinPoint joinPoint) {
		System.out.println("Executing @Before advice on method");

		MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
		System.out.println("Method: " + methodSignature);

		Object[] args = joinPoint.getArgs();

		for(Object tempArg: args) {
			System.out.println(tempArg);

			if (tempArg instanceof Account) {
				Account account = (Account) tempArg;
				System.out.println("Account name: " + account.getName());
				System.out.println("Account level: " + account.getLevel());
			}
		}
	}

}
