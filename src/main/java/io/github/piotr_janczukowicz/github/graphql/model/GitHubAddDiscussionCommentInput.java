package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddDiscussionCommentInput(
        String body,
        @Nullable String clientMutationId,
        String discussionId,
        @Nullable String replyToId) {
    public GitHubAddDiscussionCommentInput {
        requireNonNull(body, "body");
        requireNonNull(discussionId, "discussionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("discussionId", discussionId)
                .value("replyToId", replyToId)
                .build();
    }
}
