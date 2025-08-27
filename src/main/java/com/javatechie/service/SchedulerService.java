package com.javatechie.service;

import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class SchedulerService {

    @Scheduled(fixedRate = 2000)
    @SchedulerLock(name = "Unique Task Name",lockAtMostFor = "4m",lockAtLeastFor = "5s")// Executes every 5 seconds
    public void executeTask() {
        //sending notification
        System.out.println("Executing task at: " + new Date());
    }
}

