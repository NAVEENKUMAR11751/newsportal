package com.naveen.newsportal.core.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition
public @interface NaveenConfiguration {
	
	@AttributeDefinition(name="API URL PATH" ,description="gorest url path we used")
	public String goRestAPIurl()default "https://gorest.co.in/public/v2/posts";

}
