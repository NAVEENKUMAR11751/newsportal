package com.naveen.newsportal.core.services;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Component(service=Connection.class,immediate=true)
@Designate(ocd=GreetConfig.class)
public class Connection {
	
	public static final Logger log=LoggerFactory.getLogger(Connection.class);
	
	@Activate
	public void activate(GreetConfig gc) {
		log.info("Hello,I am from Connection"+gc.message());
		gc.message();
		
	}

}
