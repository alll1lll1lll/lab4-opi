package com.vladimirugol.management;

import javax.enterprise.context.SessionScoped;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;

import lombok.Data;
import lombok.Getter;

import java.io.Serializable;
import java.math.BigDecimal;

@ManagedBean(name = "sliderBean")
@Data
@SessionScoped
public class SliderBean implements Serializable {
    @Getter
    private BigDecimal x = BigDecimal.ZERO;

    @ManagedProperty(value = "#{formPointBean}")
    private FormPointBean formPointBean;

    public void setX(BigDecimal x) {
        this.x = x;
        formPointBean.setX(x);
    }

}
