package com.app.components;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SchedulerRunner {
	@Autowired
	private SchedulerService schedulerService;
	
	@Autowired
	private Runnable task1;
	
	@Autowired
	private Runnable task2;
	
	@Autowired
	private Runnable task3;
	
	@PostConstruct
	public void initSchedulers() {
		schedulerService.scheduleFixedTimeTask(task1, Instant.now().plus(5, ChronoUnit.SECONDS));
	
		schedulerService.scheduleFixedRateTask(task2, 10000l);
		
		schedulerService.scheduleFixedDelayTask(task3, 15000l);
	}
}
