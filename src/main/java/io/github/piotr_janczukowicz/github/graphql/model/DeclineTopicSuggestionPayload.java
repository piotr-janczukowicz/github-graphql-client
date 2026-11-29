package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DeclineTopicSuggestionPayload(
        @Nullable String clientMutationId,
        @Nullable String name,
        @Nullable TopicSuggestionDeclineReason reason,
        @Nullable String repositoryId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("reason", reason, TopicSuggestionDeclineReason::value)
                .value("repositoryId", repositoryId)
                .build();
    }
}
