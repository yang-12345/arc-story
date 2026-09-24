package io.github.phiseecodyhsp.arcstory.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import io.github.phiseecodyhsp.arcstory.res.ResourceLocation;

/**
 * 由 JSON 数据驱动的 Arcaea 百叶窗开合音效类型.
 *
 * @author HSP
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record ShutterAudio(@JsonProperty ResourceLocation close,
                           @JsonProperty ResourceLocation open) {
}
