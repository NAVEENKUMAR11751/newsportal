package com.naveen.newsportal.core.services;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service =Ramu.class,immediate=true)
@Designate(ocd=Ramuconfig.class) 
public class Ramu {

    private static final Logger log=LoggerFactory.getLogger(Ramu.class);

    @Activate
    public void activate(Ramuconfig rc){
        log.info("Hello,"+rc.message()+"How are you ?");
        
    }

    public void ramu(){
        log.info("Hello Sweety i am Ramu i am from ramu class");
    }
}