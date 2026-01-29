package com.naveen.newsportal.core.serviceNaveen;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate=true)
public class Sample1 {
	
	@Reference
	Sample2 s2;
	
	private static final Logger log=LoggerFactory.getLogger(Sample1.class);
	
	@Activate
	public void activate() {
		log.info("Sample1 Activated");
		s2.sample2();
	}
	
	@Deactivate
	public void deactivate() {
		log.info("Sample1 Deactivated");
	}
	
	@Modified
	public void update() {
		log.info("Sample1 Updated");
	}

}
