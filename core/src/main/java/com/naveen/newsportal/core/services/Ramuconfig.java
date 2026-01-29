package com.naveen.newsportal.core.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name="Ramu123")
public @interface Ramuconfig {

    @AttributeDefinition(name="message")
    public String message()default "Hello Naveen .....!";

}
