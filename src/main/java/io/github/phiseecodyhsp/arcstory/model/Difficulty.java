package io.github.phiseecodyhsp.arcstory.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import io.github.phiseecodyhsp.arcstory.res.ResourceLoader;
import io.github.phiseecodyhsp.arcstory.res.ResourceLocation;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record Difficulty(@JsonProperty String abbr,
                         @JsonProperty String name,
                         @JsonProperty ResourceLocation imageLocation) {

    @JsonCreator
    public Difficulty fromString(String string) {
        return ResourceLoader.loadDifficulty(ResourceLocation.difficulty(string));
    }
}
