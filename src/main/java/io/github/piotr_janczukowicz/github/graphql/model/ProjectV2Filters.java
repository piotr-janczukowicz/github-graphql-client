package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2Filters(@Nullable ProjectV2State state) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("state", state, ProjectV2State::value).build();
    }
}
