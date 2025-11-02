package com.vladimirugol.management;

import com.vladimirugol.model.PointData;
import com.vladimirugol.model.ResultPointEntity;
import com.vladimirugol.database.DataService;
import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ManagedBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "resultManagerBean")
@SessionScoped
public class ResultsManagerBean implements Serializable {

    @ManagedProperty(value = "#{dataService}")
    private DataService dataService;

    @ManagedProperty(value = "#{formPointBean}")
    private FormPointBean formPointBean;

    @ManagedProperty(value = "#{sliderBean}")
    private SliderBean sliderBean;

    private List<ResultPointEntity> results;

    @PostConstruct
    public void init() {
        results = new ArrayList<>(dataService.get());
    }

    public void addNewResult() {
        PointData pointData = new PointData(
                formPointBean.getX(),
                formPointBean.getY(),
                formPointBean.getR()
        );
        ResultPointEntity newResult = dataService.processData(pointData);
        results.add(0, newResult);
    }

    public List<ResultPointEntity> getResults() {
        return dataService.get();
    }

    public void setDataService(DataService dataService) {
        this.dataService = dataService;
    }

    public void setFormPointBean(FormPointBean formPointBean) {
        this.formPointBean = formPointBean;
    }

    public void setSliderBean(SliderBean sliderBean) {
        this.sliderBean = sliderBean;
    }

}