package io.github.phiseecodyhsp.arcstory.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import io.github.phiseecodyhsp.arcstory.res.ResourceLoader;
import io.github.phiseecodyhsp.arcstory.res.ResourceLocation;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record Paradigm(@JsonProperty ResourceLocation jacketLocation) {

    @JsonCreator
    public Paradigm fromString(String string) {
        return ResourceLoader.loadParadigm(ResourceLocation.paradigm(string));
    }
}
