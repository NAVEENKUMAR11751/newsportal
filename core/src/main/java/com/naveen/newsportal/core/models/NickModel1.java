package com.naveen.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;


@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NickModel1 {

    @ValueMapValue
    private String text;


    @ChildResource
    private List<NickChildModel1>nickmulti;



    public String getText() {
        return text;
    }

    public List<NickChildModel1> getNickmulti() {
        return nickmulti;
    }

}
