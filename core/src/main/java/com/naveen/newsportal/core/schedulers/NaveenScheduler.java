package com.naveen.newsportal.core.schedulers;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Activate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = Runnable.class,immediate = true,
    		property = {"scheduler.expression=0/10 * * * * ?"   } )


public class NaveenScheduler implements Runnable {

    private static final Logger log = LoggerFactory.getLogger(NaveenScheduler.class);

    @Activate
    protected void activate() {
        log.info("Scheduler activated and scheduled to run every 10 sec");
    }

    @Override
    public void run() {
        log.info("Scheduler running and Hello Naveen");
    }
}