package com.retail.user.aspects;



import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspects {

	/**
	 * Logs the start of method execution for any method within com.retail package
	 * @param jointPoint
	 */
	@Before("execution (* com.retail..*.*(..))")
	public void logStart(JoinPoint jointPoint) {
		System.out.println("Start execution of "+jointPoint.getSignature().getName());
	}
	
	/**
	 * Logs the end of method execution for any method within com.retail package
	 * @param jointPoint
	 */
	@After("execution (* com.retail..*.*(..))")
	public void logEnd(JoinPoint jointPoint) {
		System.out.println("End of execution of "+jointPoint.getSignature().getName());
	}

}
