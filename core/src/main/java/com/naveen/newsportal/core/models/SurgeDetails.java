package com.naveen.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class SurgeDetails {

    @ValueMapValue
    private String name;

    @ValueMapValue
    private String empid;

    @ValueMapValue
    private String gender;

    @ValueMapValue
    private String number;

    @ValueMapValue
    private Integer age;


    public String getName() {
        return name;
    }

    public String getEmpid() {
        return empid;
    }

    public String getGender() {
        return gender;
    }

    public String getNumber() {
        return number;
    }

    public Integer getAge() {
        return age;
    }
}
