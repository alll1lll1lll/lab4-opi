package com.vladimirugol.database;

import com.vladimirugol.checkPoint.HitChecker;
import com.vladimirugol.mbean.MBeanRegistrationService;
import com.vladimirugol.model.PointData;
import com.vladimirugol.model.ResultPointEntity;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Stateless
public class DataService {

    @PersistenceContext(unitName = "se.ifmo.web3")
    private EntityManager em;

    @EJB
    private MBeanRegistrationService mbeanService;

    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("HH:mm:ss");

    public ResultPointEntity processData(PointData req) {
        long startTime = System.nanoTime();

        boolean isHit = HitChecker.checkHit(req);
        String currentTime = LocalTime.now().format(DTF);

        if (mbeanService != null) {
            mbeanService.getClickInterval().recordClick();
            mbeanService.getPointStats().recordPoint(isHit);
        }

        ResultPointEntity result = new ResultPointEntity(
                req.getX(),
                req.getY(),
                req.getR(),
                isHit,
                currentTime,
                System.nanoTime() - startTime
        );

        em.persist(result);
        return result;
    }

    public List<ResultPointEntity> get() {
        return em.createQuery(
                "SELECT r FROM ResultPointEntity r ORDER BY r.id DESC",
                ResultPointEntity.class
        ).setMaxResults(100).getResultList();
    }

    public List<ResultPointEntity> getForInterval(int hours, int minutes) {
        LocalDateTime startTime = LocalDateTime.now().minusHours(hours).minusMinutes(minutes);
        TypedQuery<ResultPointEntity> query = em.createQuery(
                "SELECT r FROM ResultPointEntity r WHERE r.creationTimestamp >= :startTime ORDER BY r.id DESC",
                ResultPointEntity.class
        );
        query.setParameter("startTime", startTime);
        return query.getResultList();
    }
}
