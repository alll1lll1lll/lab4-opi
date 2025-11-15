package com.vladimirugol.scheduler;


import com.vladimirugol.database.DataService;
import com.vladimirugol.mail.EmailService;
import com.vladimirugol.model.ResultPointEntity;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;
@Stateless
public class ReportingService {

    @Inject
    private DataService dataService;

    @Inject
    private EmailService emailService;

    public void sendStatisticsReport(String userEmail,  int intervalHours, int intervalMinutes) {
        List<ResultPointEntity> points = dataService.getForInterval(intervalHours, intervalMinutes);

        long total = points.size();
        long hit = points.stream().filter(ResultPointEntity::isHit).count();
        long miss = total - hit;

        String report = "Your point report:\n" +
                "------------------------\n" +
                "All points: " + total + "\n" +
                "Hit: " + hit + "\n" +
                "Miss: " + miss + "\n\n" +
                "Send from Web3.";
        try {
            emailService.sendEmail(userEmail, "Point report", report);
            System.out.println("Email sent successfully to " + userEmail);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}