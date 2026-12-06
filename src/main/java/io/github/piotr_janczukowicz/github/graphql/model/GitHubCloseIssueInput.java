package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCloseIssueInput(
        @Nullable String clientMutationId,
        @Nullable GitHubIssueEventConfidenceLevel confidence,
        @Nullable String duplicateIssueId,
        @Nullable Boolean isSuggestion,
        String issueId,
        @Nullable String rationale,
        @Nullable GitHubIssueClosedStateReason stateReason) {
    public GitHubCloseIssueInput {
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("confidence", confidence, GitHubIssueEventConfidenceLevel::value)
                .value("duplicateIssueId", duplicateIssueId)
                .value("isSuggestion", isSuggestion)
                .value("issueId", issueId)
                .value("rationale", rationale)
                .value("stateReason", stateReason, GitHubIssueClosedStateReason::value)
                .build();
    }
}
