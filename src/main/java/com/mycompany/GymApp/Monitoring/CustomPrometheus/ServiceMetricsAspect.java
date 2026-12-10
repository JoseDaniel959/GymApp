package com.mycompany.GymApp.Monitoring.CustomPrometheus;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceMetricsAspect {

    private final MeterRegistry registry;

    public ServiceMetricsAspect(MeterRegistry registry) {
        this.registry = registry;
    }

    @Around("execution(* com.mycompany.GymApp.service..*(..))")
    public Object measure(ProceedingJoinPoint pjp) throws Throwable {
        String cls = pjp.getSignature().getDeclaringType().getSimpleName();
        String method = pjp.getSignature().getName();
        Timer.Sample sample = Timer.start(registry);
        String outcome = "success";
        try {
            return pjp.proceed();
        } catch (Throwable t) {
            outcome = "failure";
            throw t;
        } finally {
            sample.stop(Timer.builder("gymapp.service.calls")
                    .tag("class", cls)
                    .tag("method", method)
                    .tag("outcome", outcome)
                    .register(registry));
        }
    }
}