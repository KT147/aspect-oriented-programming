package com.example.aspect_oriented_programming.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LuvAopExpressions {

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.* (..))")
	public void forDaoPackage() {}

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.get* (..))")
	public void getter() {}

	@Pointcut("execution (* com.example.aspect_oriented_programming.dao.*.set* (..))")
	public void setter() {}

	@Pointcut("forDaoPackage() && !(getter() || setter())")
	public void forDaoPackageNoGetterSetter() {}
}
