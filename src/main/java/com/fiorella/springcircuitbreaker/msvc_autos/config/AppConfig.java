package com.fiorella.springcircuitbreaker.msvc_autos.config;

import java.time.Duration;

import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;

@Configuration
public class AppConfig {
    @Bean
    Customizer<Resilience4JCircuitBreakerFactory> customizerCircuitBreaker()
    {
        return (factory) -> factory.configureDefault(id->{
            return new Resilience4JConfigBuilder(id)
            .circuitBreakerConfig(
                CircuitBreakerConfig.custom()
                .slidingWindowSize(15)
                .failureRateThreshold(40)
                .waitDurationInOpenState(Duration.ofSeconds(5L))
                .permittedNumberOfCallsInHalfOpenState(3)
                .build()
            )
            .timeLimiterConfig(TimeLimiterConfig.custom().timeoutDuration(Duration.ofSeconds(4L)).build())
            .build();
        });
    }

}
