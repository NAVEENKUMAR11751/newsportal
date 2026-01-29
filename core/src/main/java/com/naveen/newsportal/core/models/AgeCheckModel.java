
package com.naveen.newsportal.core.models;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.api.resource.Resource;

@Model(
    adaptables = { Resource.class, SlingHttpServletRequest.class },
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL,
    resourceType = "newsportal/components/details"
)

public class AgeCheckModel {

    // Inject properties from the component
    @ValueMapValue
    private String age;

    @ValueMapValue
    private String text;

//     // Method to check if age >= 18
    @PostConstruct
     public boolean isAgeAbove18() {
         try {
             int ageInt = Integer.parseInt(age);
             return ageInt >= 18;
         } catch (NumberFormatException e) {
             return false;
         }
     }

//    public int getAgeInt() {
//        try {
//            return Integer.parseInt(age);
//        } catch (NumberFormatException e) {
//            return 0; 
//        }
//    }

    
    public String getAge() {
        return age;
    }

    public String getText() {
        return text;
    }
}
