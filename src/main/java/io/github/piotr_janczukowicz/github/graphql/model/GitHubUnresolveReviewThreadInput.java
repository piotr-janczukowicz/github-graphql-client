package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUnresolveReviewThreadInput(@Nullable String clientMutationId, String threadId) {
    public GitHubUnresolveReviewThreadInput {
        requireNonNull(threadId, "threadId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("threadId", threadId)
                .build();
    }
}
