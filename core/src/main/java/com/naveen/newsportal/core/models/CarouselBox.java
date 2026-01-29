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
    resourceType = "newsportal/components/Carousel",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CarouselBox {


    @ValueMapValue
    private String boxname;

    @ValueMapValue
    private String image;

    public String getBoxname() {
        return boxname;
    }

    public String getImage() {
        return image;
    }

    
    @ChildResource
    private List<CarouselPerson> carouselperson;

    public List<CarouselPerson> getCarouselperson() {
        return carouselperson;
    }

    
}
