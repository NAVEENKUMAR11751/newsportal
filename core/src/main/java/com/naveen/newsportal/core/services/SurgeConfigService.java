package com.naveen.newsportal.core.services;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = SurgeConfigService.class, immediate = true)
@Designate(ocd = SurgeConfig.class)
public class SurgeConfigService {

    private static final Logger log = LoggerFactory.getLogger(SurgeConfigService.class);

    @Activate
    public void activate(SurgeConfig config) {
        log.info("Hello, I am from SurgeConfigService");
        log.info("Name from OSGi Config: {}", config.Name());
    }
}
