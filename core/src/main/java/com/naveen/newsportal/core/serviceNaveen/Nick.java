package com.naveen.newsportal.core.serviceNaveen;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate=true)
public class Nick {
	
	private static final Logger log=LoggerFactory.getLogger(Nick.class);

	@Activate
	public void activate(){
		log.info("nick activated");
	}

	@Deactivate
	public void deactivate(){
		log.info("nick deactivated");

	}

	@Modified
	public void update(){
		log.info("nick upadated");

	}

	


}
