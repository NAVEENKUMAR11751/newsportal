package com.naveen.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    resourceType = "newsportal/components/Carousel",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CarouselPerson {

    @ValueMapValue
    private String personname;

    public String getPersonname() {
        return personname;
    }
}
