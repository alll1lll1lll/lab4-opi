package com.vladimirugol.model;
import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="result")
@NoArgsConstructor
@Data
public class ResultPointEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r;
    private boolean hit;
    private String currentTime;
    private long execMs;

    @Column(name = "creation_timestamp")
    private LocalDateTime creationTimestamp;

    public ResultPointEntity(BigDecimal x, BigDecimal y, BigDecimal r, boolean hit, String currentTime, Long execMs) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.currentTime = currentTime;
        this.execMs = execMs;
        this.creationTimestamp = LocalDateTime.now();
    }
}
