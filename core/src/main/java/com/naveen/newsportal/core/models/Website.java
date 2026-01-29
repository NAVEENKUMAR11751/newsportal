package com.naveen.newsportal.core.models;
import java.util.List;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = {Resource.class, SlingHttpServletRequest.class},
    resourceType = "newsportal/components/Header",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Website {


    @ValueMapValue
    private String text;

    @ValueMapValue
    private String image;

    @ChildResource
    private List<WebsiteChild> header;

    @ValueMapValue
    private String checkbox;

    public String getText() {
        return text;
    }

    public String getImage() {
        return image;
    }

    public List<WebsiteChild> getHeader() {
        return header;
    }

    public String getCheckbox() {
        return checkbox;
    }


    

}
