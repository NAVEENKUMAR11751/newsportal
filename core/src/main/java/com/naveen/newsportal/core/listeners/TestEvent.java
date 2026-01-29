package com.naveen.newsportal.core.listeners;


import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.day.cq.replication.ReplicationAction;

@Component(service=EventHandler.class,immediate=true,
            property = {EventConstants.EVENT_TOPIC+ "=" + ReplicationAction.EVENT_TOPIC,
            EventConstants.EVENT_FILTER + "=(&(type=ACTIVATE)(paths=/content/newsportal/us/en/article-details/*))"
        })

        public class TestEvent implements EventHandler {

    private static final Logger log=LoggerFactory.getLogger(TestEvent.class);

    @Override
    public void handleEvent(Event event) {
        log.info("I am EventHnadler TESTHANDLER");
    }

}
