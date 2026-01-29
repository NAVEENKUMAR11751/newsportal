package com.naveen.newsportal.core.models;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = {Resource.class, SlingHttpServletRequest.class},
    resourceType = "newsportal/components/Header",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class WebsiteChild {


    @ValueMapValue
    private String oname;

    @ValueMapValue
    private String date;

    public String getOname() {
        return oname;
    }

    public String getDate() {
        return date;
    }

    
}
