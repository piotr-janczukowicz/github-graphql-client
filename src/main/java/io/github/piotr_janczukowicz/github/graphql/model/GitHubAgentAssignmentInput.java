package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAgentAssignmentInput(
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
