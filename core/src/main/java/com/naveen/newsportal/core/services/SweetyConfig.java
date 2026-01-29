package com.naveen.newsportal.core.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name="Sweety123")
public @interface SweetyConfig {
    @AttributeDefinition(name="message")
    String greeting() default "Hello,I am Sweety from SweetyConfig";
}

