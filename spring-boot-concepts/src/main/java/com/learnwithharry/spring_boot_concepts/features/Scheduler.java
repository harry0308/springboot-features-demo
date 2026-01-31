package com.learnwithharry.spring_boot_concepts.features;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class Scheduler {

    @Scheduled(fixedRate = 1000)
    public void schedularFixedRateMethod(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String localTime = LocalDateTime.now().format(formatter);

        System.out.println("fixedRate schedular working "+ localTime);
    }

    @Scheduled(fixedDelay = 5000)
    public void schedularFixedDelayMethod(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String localTime = LocalDateTime.now().format(formatter);

        System.out.println("fixedDelay schedular working "+ localTime);
    }

}
