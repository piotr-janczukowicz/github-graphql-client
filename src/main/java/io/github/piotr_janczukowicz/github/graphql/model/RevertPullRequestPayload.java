package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RevertPullRequestPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable Boolean draft,
        String pullRequestId,
        @Nullable String title) {
    public RevertPullRequestPayload {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("draft", draft)
                .value("pullRequestId", pullRequestId)
                .value("title", title)
                .build();
    }
}
