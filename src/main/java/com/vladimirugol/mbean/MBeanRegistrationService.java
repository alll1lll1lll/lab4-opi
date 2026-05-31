package com.vladimirugol.mbean;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

@Singleton
@Startup
public class MBeanRegistrationService {

    public static final String POINT_STATS_OBJECT_NAME = "com.vladimirugol:type=PointStats";
    public static final String CLICK_INTERVAL_OBJECT_NAME = "com.vladimirugol:type=ClickInterval";

    private PointStats pointStats;
    private ClickInterval clickInterval;

    @PostConstruct
    public void init() {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        try {
            pointStats = new PointStats();
            ObjectName pointStatsName = new ObjectName(POINT_STATS_OBJECT_NAME);
            if (mbs.isRegistered(pointStatsName)) {
                mbs.unregisterMBean(pointStatsName);
            }
            mbs.registerMBean(pointStats, pointStatsName);

            clickInterval = new ClickInterval();
            ObjectName clickIntervalName = new ObjectName(CLICK_INTERVAL_OBJECT_NAME);
            if (mbs.isRegistered(clickIntervalName)) {
                mbs.unregisterMBean(clickIntervalName);
            }
            mbs.registerMBean(clickInterval, clickIntervalName);

            System.out.println("[MBean] PointStats registered: " + POINT_STATS_OBJECT_NAME);
            System.out.println("[MBean] ClickInterval registered: " + CLICK_INTERVAL_OBJECT_NAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PointStats getPointStats() {
        return pointStats;
    }

    public ClickInterval getClickInterval() {
        return clickInterval;
    }

    @PreDestroy
    public void destroy() {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        try {
            ObjectName pointStatsName = new ObjectName(POINT_STATS_OBJECT_NAME);
            if (mbs.isRegistered(pointStatsName)) {
                mbs.unregisterMBean(pointStatsName);
            }
            ObjectName clickIntervalName = new ObjectName(CLICK_INTERVAL_OBJECT_NAME);
            if (mbs.isRegistered(clickIntervalName)) {
                mbs.unregisterMBean(clickIntervalName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
