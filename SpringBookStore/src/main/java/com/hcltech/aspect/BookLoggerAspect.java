package com.hcltech.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class BookLoggerAspect {
	
     Logger logger = LoggerFactory.getLogger(BookLoggerAspect.class);
     @Around("execution(* com.hcltech.Service.BookServiceImpl.*(..))")
     public Object logService(ProceedingJoinPoint joinPoint )  throws Throwable  {
		String methodName =joinPoint.getSignature().getName();
		Object [] args=joinPoint.getArgs();
		Object result = null;
		logger.info("method is called :{}",methodName);
		
		try {
			result =joinPoint.proceed();
			logger.info("method {} is succes returned with {}",methodName,result);
		} catch (Throwable e) {
			logger.error("exception from methodname :{} The message {}",methodName,e.getMessage());
			throw e;
		}
		return result;
		
     }

 

}
