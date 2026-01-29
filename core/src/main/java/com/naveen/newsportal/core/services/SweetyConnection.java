package com.naveen.newsportal.core.services;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate =true)
@Designate(ocd=SweetyConfig.class)
public class SweetyConnection {
    private static final Logger log=LoggerFactory.getLogger(SweetyConnection.class);

    @Activate
    public void activate(SweetyConfig sc){
        log.info(sc.greeting());

    }

}
