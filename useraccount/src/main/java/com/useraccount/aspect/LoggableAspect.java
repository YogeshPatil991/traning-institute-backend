package com.useraccount.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;

public class LoggableAspect {

    public Object log(final ProceedingJoinPoint joinPoint) throws Throwable {
        final Logger  logger = LoggerFactory.getLogger(getClass());
        final MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        final Method method = signature.getMethod();
        final String methodName = method.getName();

        boolean showParams = method.getAnnotation(Loggable.class).params();

        StringBuilder methodLog = new StringBuilder();
        methodLog.append(String.format("Entering method '%S' ", methodName));
        if(showParams && joinPoint.getArgs().length > 0) {
            methodLog.append(String.format("with params '%s'", joinPoint.getArgs()));
        }

        logger.info(methodLog.toString());
        final Object[] args = joinPoint.getArgs();
        logger.info("Exiting method '{}' ", methodName);
        return joinPoint.proceed(args);
    }
}
