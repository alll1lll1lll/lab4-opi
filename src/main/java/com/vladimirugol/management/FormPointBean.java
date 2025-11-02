package com.vladimirugol.management;

import javax.enterprise.context.SessionScoped;
import javax.faces.bean.ManagedBean;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@ManagedBean(name = "formPointBean")
@SessionScoped
@Data
public class FormPointBean implements Serializable {
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r = BigDecimal.valueOf(1.0);
}
