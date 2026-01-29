package com.naveen.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NickChildModel {
    @ValueMapValue
    private String lname;

    @ValueMapValue
    private String fname;

    @ValueMapValue
    private String desc;

     @ValueMapValue
    private String image;

    public String getLname() {
        return lname;
    }

    public String getFname() {
        return fname;
    }

    public String getDesc() {
        return desc;
    }

    public String getImage() {
        return image;
    }

   

}
