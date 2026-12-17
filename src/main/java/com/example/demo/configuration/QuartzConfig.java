package com.example.demo.configuration;

import com.example.demo.mailAlert.StockCheckMail;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail stockJobDetail() {
        return JobBuilder.newJob(StockCheckMail.class)
                .withIdentity("stockCheckJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger stockTrigger(JobDetail stockJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(stockJobDetail)
                .withSchedule(SimpleScheduleBuilder.simpleSchedule().withIntervalInHours(1))
                .build();
    }
}