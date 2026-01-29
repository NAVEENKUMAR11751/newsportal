package com.naveen.newsportal.core.models;

import java.util.List;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

@Model(
    adaptables = Resource.class,
    resourceType = "newsportal/components/Carousel",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CarouselMain {

    @ChildResource
    private List<CarouselBox> carouselbox;


    public List<CarouselBox> getCarouselbox() {
        return carouselbox;
    }

}
