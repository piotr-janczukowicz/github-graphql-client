package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckSuiteFilter(
        @Nullable Integer appId, @Nullable String checkName) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("appId", appId)
                .value("checkName", checkName)
                .build();
    }
}
