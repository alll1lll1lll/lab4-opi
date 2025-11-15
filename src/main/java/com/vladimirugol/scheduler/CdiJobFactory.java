package com.vladimirugol.scheduler;

import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import org.quartz.simpl.SimpleJobFactory;
import org.quartz.spi.TriggerFiredBundle;

public class CdiJobFactory extends SimpleJobFactory {

    private BeanManager beanManager;

    public CdiJobFactory() {
        try {
            this.beanManager = (BeanManager) new InitialContext().lookup("java:comp/BeanManager");
        } catch (NamingException e) {
            throw new RuntimeException("Couldn't find BeanManager in JNDI", e);
        }
    }

    protected Object createJobInstance(TriggerFiredBundle bundle) throws Exception {
        final Class jobClass = bundle.getJobDetail().getJobClass();
        Bean<?> bean = beanManager.getBeans(jobClass).iterator().next();
        CreationalContext<?> creationalContext = beanManager.createCreationalContext(bean);

        Object jobInstance = beanManager.getReference(bean, jobClass, creationalContext);

        return jobInstance;
    }
}