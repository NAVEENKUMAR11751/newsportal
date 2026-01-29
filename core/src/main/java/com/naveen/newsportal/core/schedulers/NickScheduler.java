package com.naveen.newsportal.core.schedulers;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Runnable.class,immediate=true,
			property = {"scheduler.expression=0/10 * * * * ?" })


public class NickScheduler implements Runnable {
	
	private static final Logger log=LoggerFactory.getLogger(NickScheduler.class);
	
	@Activate
	public void activate() {
		log.info("I am NickScheduler I will run every 10sec");
	}
	
	
	@Override
	public void run() {
		
		log.info("I am nick scheduler from NickScheduler ");
		
	}

}
