package com.darshani.example.Logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);


    @Around("execution(* com.darshani.example..*(..))")
    public Object logExecutionDetails(ProceedingJoinPoint joinPoint) throws Throwable {
       
        logger.info("Started: {}", joinPoint.getSignature());

        List<Object> argsList = Arrays.asList(joinPoint.getArgs());
        logger.info("Arguments: {}", argsList);

        
        Object result = joinPoint.proceed();

      
        logger.info("Finished: {}", joinPoint.getSignature());

     
        logger.info("Returned: {}", result);

        return result;
    }
}
