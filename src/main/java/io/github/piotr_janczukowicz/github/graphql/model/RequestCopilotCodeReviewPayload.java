package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RequestCopilotCodeReviewPayload(
        @Nullable String clientMutationId,
        String pullRequestId,
        @Nullable CopilotCodeReviewEffort reviewEffort) {
    public RequestCopilotCodeReviewPayload {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("pullRequestId", pullRequestId)
                .value("reviewEffort", reviewEffort, CopilotCodeReviewEffort::value)
                .build();
    }
}
