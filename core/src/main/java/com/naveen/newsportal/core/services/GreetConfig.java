package com.naveen.newsportal.core.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition
public @interface GreetConfig {
	
	@AttributeDefinition(name="Message")
	String message()default "Hello Nick,how are you?";

}
