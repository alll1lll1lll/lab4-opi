package com.vladimirugol.management;

import com.vladimirugol.mail.EmailService;
import com.vladimirugol.model.PointData;
import com.vladimirugol.model.ResultPointEntity;
import com.vladimirugol.database.DataService;
import com.vladimirugol.scheduler.SchedulerService;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ManagedBean;
import javax.inject.Inject;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "resultManagerBean")
@SessionScoped
public class ResultsManagerBean implements Serializable {

    @Setter
    @Inject
    private DataService dataService;

    @Inject
    private SchedulerService schedulerService;

    @Inject
    private EmailService emailService;

    @Setter
    @ManagedProperty(value = "#{formPointBean}")
    private FormPointBean formPointBean;

    @Setter
    @ManagedProperty(value = "#{sliderBean}")
    private SliderBean sliderBean;

    @Getter
    private List<ResultPointEntity> results;

    @Setter
    @Getter
    private int intervalHours = 1;

    @Setter
    @Getter
    private int intervalMin = 1;

    @Setter
    @Getter
    private String userEmail;

    @PostConstruct
    public void init() {
        results = new ArrayList<>(dataService.get());
    }
    public void scheduleStatisticsReport() {
        if (userEmail != null && !userEmail.isEmpty() && (intervalHours > 0 || intervalMin > 0)) {
            System.out.println("Trying ot schedule an email job.");
            schedulerService.scheduleEmailJob(intervalHours, intervalMin, userEmail);
        }
    }

    public void addNewResult() {
        BigDecimal xValue;
        if (sliderBean != null && sliderBean.getX() != null) {
            xValue = sliderBean.getX();
        } else if (formPointBean.getX() != null) {
            xValue = formPointBean.getX();
        } else {
            xValue = BigDecimal.ZERO;
        }
        
        PointData pointData = new PointData(
                xValue,
                formPointBean.getY(),
                formPointBean.getR()
        );
        ResultPointEntity newResult = dataService.processData(pointData);
        results.add(0, newResult);
    }
}