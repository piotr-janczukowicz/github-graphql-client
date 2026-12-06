package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRemoveReactionInput(
        @Nullable String clientMutationId, GitHubReactionContent content, String subjectId) {
    public GitHubRemoveReactionInput {
        requireNonNull(content, "content");
        requireNonNull(subjectId, "subjectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("content", content, GitHubReactionContent::value)
                .value("subjectId", subjectId)
                .build();
    }
}
