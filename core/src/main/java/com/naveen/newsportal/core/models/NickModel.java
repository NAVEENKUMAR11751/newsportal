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
    resourceType = "newsportal/components/multi",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NickModel {


    @ValueMapValue
    private String text;

    @ChildResource
    private List<NickChildModel> multi;

    
    public String getText() {
        return text;
    }

    public List<NickChildModel> getMulti() {
        return multi;
    }

}
