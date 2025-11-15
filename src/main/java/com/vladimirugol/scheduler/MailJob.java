package com.vladimirugol.scheduler;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import javax.enterprise.context.ApplicationScoped;
import javax.naming.InitialContext;
import javax.naming.NamingException;

@ApplicationScoped
public class MailJob implements Job {

    private ReportingService reportingService;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        try {
            String userEmail = context.getMergedJobDataMap().getString("userEmail");
            int intervalHours = context.getMergedJobDataMap().getInt("intervalHours");
            int intervalMinutes = context.getMergedJobDataMap().getInt("intervalMinutes");

            try {
                InitialContext ic = new InitialContext();
                reportingService = (ReportingService) ic.lookup("java:global/web3/ReportingService");
                } catch (NamingException e) {
                    e.printStackTrace();
                    throw new JobExecutionException("Failed to lookup ReportingService", e);
            }
            if (reportingService == null) {
                throw new JobExecutionException("ReportingService is null after lookup!");
            }
            reportingService.sendStatisticsReport(userEmail, intervalHours, intervalMinutes);
        } catch (Exception e) {
            e.printStackTrace();
            throw new JobExecutionException(e);
        }
    }
}