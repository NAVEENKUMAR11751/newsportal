package com.naveen.newsportal.core.listeners;

import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.PersistenceException;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.day.cq.replication.ReplicationAction;
import com.naveen.newsportal.core.services.NaveenRes;

@Component(
    service = EventHandler.class,immediate =true,
    property = {
        EventConstants.EVENT_TOPIC + "=" + ReplicationAction.EVENT_TOPIC,
        EventConstants.EVENT_FILTER + "=(&(type=ACTIVATE)(paths=/content/newsportal/us/en/article-details/*))"
    }
)
public class NaveenEvent implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(NaveenEvent.class);
		
		@Reference
	    NaveenRes Naveen;

		
		@Override
		public void handleEvent(Event event) {
			LOG.info("I am Naveen. Inside the event handler, I trigger an event");
			
			String[] paths = (String[])event.getProperty("paths");
			for(String path: paths) {
				
			
				ResourceResolver resolver = Naveen.getResourceResolver();
				Resource contentResource = resolver.getResource(path + "/jcr:content");
				ModifiableValueMap mprop = contentResource.adaptTo(ModifiableValueMap.class);
				
				mprop.put("PageActivated",true);
				
				try {
					resolver.commit();
					resolver.close();
					
				}catch(PersistenceException e) {
					
				e.printStackTrace();
				}
				
			}
			
		}

	}
