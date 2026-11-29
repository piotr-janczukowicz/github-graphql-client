package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AgentAssignmentInput(
        @Nullable String baseRef,
        @Nullable String customAgent,
        @Nullable String customInstructions,
        @Nullable String targetRepositoryId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("baseRef", baseRef)
                .value("customAgent", customAgent)
                .value("customInstructions", customInstructions)
                .value("targetRepositoryId", targetRepositoryId)
                .build();
    }
}
