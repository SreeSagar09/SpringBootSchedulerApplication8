package com.app.components;

import java.time.Instant;

public interface SchedulerService {
	
	public void scheduleFixedTimeTask(Runnable runnable, Instant startTime);
	
	public void scheduleFixedDelayTask(Runnable runnable, Long delayPeriod);
	
	public void scheduleFixedRateTask(Runnable runnable, Long ratePeriod);
	
	public void cancelAllSchedulers();
}
