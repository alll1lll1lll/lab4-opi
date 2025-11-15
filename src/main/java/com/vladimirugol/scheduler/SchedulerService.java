package com.vladimirugol.scheduler;


import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import java.util.Date;
import java.util.UUID;

@Singleton
@Startup
public class SchedulerService {
    private Scheduler scheduler;

    @PostConstruct
    public void init() {
        try {
            SchedulerFactory schedulerFactory = new StdSchedulerFactory();
            scheduler = schedulerFactory.getScheduler();
            scheduler.setJobFactory(new CdiJobFactory());
            scheduler.start();
        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }

    public void scheduleEmailJob(int hours, int minutes, String userEmail) {
        try {
            JobDataMap map = new JobDataMap();
            map.put("userEmail", userEmail);
            map.put("intervalHours", hours);
            map.put("intervalMinutes", minutes);
            JobDetail job = JobBuilder.newJob(MailJob.class)
                    .withIdentity("emailJob-" + UUID.randomUUID(), "statistics")
                    .usingJobData(map)
                    .build();

            System.out.println("Job created.");
            long delayInMillis = (long) hours * 3600 * 1000 + (long) minutes * 60 * 1000;
            Date runTime = new Date(System.currentTimeMillis() + delayInMillis);

            System.out.printf("Scheduled: %s\n",runTime);

            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity("emailTrigger-" + UUID.randomUUID(), "statistics")
                    .startAt(runTime)
                    .build();

            scheduler.scheduleJob(job, trigger);
        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }


    @PreDestroy
    public void shutdown() {
        try {
            if (scheduler != null) {
                scheduler.shutdown();
            }
        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }
}