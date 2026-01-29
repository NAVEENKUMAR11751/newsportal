package com.naveen.newsportal.core.serviceNaveen;

import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Nicky.class,immediate=true)
public class Nicky {
	private static final Logger log=LoggerFactory.getLogger(Nicky.class);
	
	public void nicky() {
		log.info("Hello Nicki , I am from Nicky class methode");
	}
}
