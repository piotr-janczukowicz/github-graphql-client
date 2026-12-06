package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCloseDiscussionInput(
        @Nullable String clientMutationId,
        String discussionId,
        @Nullable GitHubDiscussionCloseReason reason) {
    public GitHubCloseDiscussionInput {
        requireNonNull(discussionId, "discussionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("discussionId", discussionId)
                .value("reason", reason, GitHubDiscussionCloseReason::value)
                .build();
    }
}
