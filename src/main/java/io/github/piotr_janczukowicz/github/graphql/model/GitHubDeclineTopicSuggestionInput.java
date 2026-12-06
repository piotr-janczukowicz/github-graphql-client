package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDeclineTopicSuggestionInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        @Nullable GitHubTopicSuggestionDeclineReason reason,
        @Nullable String repositoryId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("reason", reason, GitHubTopicSuggestionDeclineReason::value)
                .value("repositoryId", repositoryId)
                .build();
    }
}
