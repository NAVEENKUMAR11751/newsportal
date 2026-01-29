package com.naveen.newsportal.core.listeners;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.day.cq.replication.ReplicationAction;

@Component(
    service = EventHandler.class,
    property = {
        EventConstants.EVENT_TOPIC + "=" + ReplicationAction.EVENT_TOPIC,
        EventConstants.EVENT_FILTER + "=(&(type=ACTIVATE)(paths=/content/newsportal/us/en/article-details/*))"
    }
)
public class SampleEventHan implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(SampleEventHan.class);

		
		@Override
		public void handleEvent(Event event) {
			LOG.info("I am Sample and Nick");
			}
			
}


