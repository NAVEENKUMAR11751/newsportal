package com.naveen.newsportal.core.models;


import java.util.List;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

@Model(adaptables = {Resource.class,SlingHttpServletRequest.class},
resourceType = "newsportal/components/details", 
defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)

public class NaveenModel {

	@ChildResource
	private List<MultiFieldModel> detailsm;

	public List<MultiFieldModel> getDetailsm() {
		return detailsm;
	}

}
