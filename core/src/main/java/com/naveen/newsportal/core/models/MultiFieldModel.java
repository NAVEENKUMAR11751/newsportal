package com.naveen.newsportal.core.models;


import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class)
public class MultiFieldModel {

    @ValueMapValue
    private String text;

    @ValueMapValue
    private String desc;

	@ValueMapValue
    private String image;

	public String getText() {
		return text;
	}

	public String getImage() {
		return image;
	}

	public String getDesc() {
		return desc;
	}
}
