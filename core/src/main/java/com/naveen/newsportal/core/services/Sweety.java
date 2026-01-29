package com.naveen.newsportal.core.services;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true)
public class Sweety {

    @Reference 
    Ramu r;

    private static final Logger log=LoggerFactory.getLogger(Sweety.class);

    @Activate
    public void activate(){
        log.info("I am activated from Sweety class ");
        r.ramu();
    }

    @Deactivate
    public void deactivate(){
        log.info("I am deactivated from Sweety");
    }

    @Modified
    public void modified(){
        log.info("i am updated  from Sweety");
    }


}
