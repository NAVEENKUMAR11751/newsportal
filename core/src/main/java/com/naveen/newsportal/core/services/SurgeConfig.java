package com.naveen.newsportal.core.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "Surge Configuration",
        description = "OSGi configuration for Surge settings"
)
public @interface SurgeConfig {

    @AttributeDefinition(
            name = "Name",
            description = "Name of the Person"
    )
    String Name() default "Nick";
}
