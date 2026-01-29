package com.naveen.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class YouTubeVideoModel {

    @ValueMapValue
    private String youtubeId;

    @ValueMapValue
    private String coverImage;

    public String getYoutubeId() {
        return youtubeId;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public String getEmbedUrl() {
        if (youtubeId == null || youtubeId.isEmpty()) {
            return "";
        }
        return "https://www.youtube.com/embed/" + youtubeId + "?enablejsapi=1&rel=0";
    }
}
