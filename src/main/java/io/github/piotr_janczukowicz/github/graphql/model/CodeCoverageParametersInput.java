package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CodeCoverageParametersInput(
        @Nullable Double maxCoverageDrop, @Nullable Double minimumCoverage) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("maxCoverageDrop", maxCoverageDrop)
                .value("minimumCoverage", minimumCoverage)
                .build();
    }
}
