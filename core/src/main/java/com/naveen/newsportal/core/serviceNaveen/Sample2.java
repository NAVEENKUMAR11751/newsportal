package com.naveen.newsportal.core.serviceNaveen;

import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Sample2.class,immediate=true)
public class Sample2 {
	
	private static final Logger log=LoggerFactory.getLogger(Sample2.class);
	
	public void sample2() {
		
	}

}
