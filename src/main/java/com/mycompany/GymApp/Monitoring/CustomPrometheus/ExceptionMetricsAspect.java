package com.mycompany.GymApp.Monitoring.CustomPrometheus;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@Aspect
@Component
public class ExceptionMetricsAspect {

    private final MeterRegistry registry;

    public ExceptionMetricsAspect(MeterRegistry registry) {
        this.registry = registry;
    }

    @AfterThrowing(
        pointcut = "execution(* com.mycompany.GymApp.service..*(..))",
        throwing = "ex")
    public void count(JoinPoint jp, Throwable ex) {
        Counter.builder("gymapp.service.exceptions")
                .description("Exceptions thrown by service methods")
                .tag("class", jp.getTarget().getClass().getSimpleName())
                .tag("method", jp.getSignature().getName())
                .tag("exception", ex.getClass().getSimpleName())
                .register(registry)
                .increment();
    }
}