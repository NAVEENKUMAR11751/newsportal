package com.naveen.newsportal.core.serviceNaveen;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Sweety.class,immediate=true)
public class Sweety {
	
	private static final Logger log=LoggerFactory.getLogger(Sweety.class);
	
	@Activate
	public void activatedN() {
		log.info("Hello I am Sweety Now I Activated");
	}
	
	@Deactivate
	public void deactivatedN() {
		log.info("Hello I am Sweety Now I Deactivated");
	}
	
	@Modified
	public void updatedN() {
		log.info("Hello I am Sweety Now I Updated");
	}
	
}
