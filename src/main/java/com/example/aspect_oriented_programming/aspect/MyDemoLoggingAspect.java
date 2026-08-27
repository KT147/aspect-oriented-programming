package com.example.aspect_oriented_programming.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.* (..))")
	private void forDaoPackage() {}

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.get* (..))")
	private void getter() {}

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.set* (..))")
	private void setter() {}

	@Pointcut("forDaoPackage() && !(getter() || setter())")
	private void forDaoPackageNoGetterSetter() {}

	@Before("forDaoPackageNoGetterSetter()")
	public void beforeAddAccountAdvice() {
		System.out.println("Executing @Before advice on method");
	}

	@Before("forDaoPackageNoGetterSetter()")
	public void performApiAnalytics() {
		System.out.println("Performing API analytics");
	}
}
