package com.adl.et.telco.mvno.servicecatalog.application.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ConcurrentTaskExecutor;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import java.util.concurrent.Executors;

/**
 * Web configuration of the service. The pooled {@code RestTemplate} and the {@code queryExecutor}
 * used by the repositories are contributed by tmf-plugin, only the executor for the asynchronous
 * calls made by this service is defined here.
 */
@Slf4j
@Configuration
public class WebConfiguration {

    @Bean(name = "asyncExecutor")
    public TaskExecutor transactionalExecutor(@Value("${thread.count.dbapiexecutor}") int threads) {

        ConcurrentTaskExecutor executor = new ConcurrentTaskExecutor(Executors.newFixedThreadPool(threads));
        // Decorate with request attributes for HttpServletRequest header access.
        executor.setTaskDecorator(runnable -> {
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();

            return () -> {
                RequestContextHolder.setRequestAttributes(requestAttributes);

                runnable.run();
            };
        });

        return executor;
    }
}
