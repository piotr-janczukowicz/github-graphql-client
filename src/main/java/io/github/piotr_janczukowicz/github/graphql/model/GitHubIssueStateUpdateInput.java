package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubIssueStateUpdateInput(
        @Nullable GitHubIssueEventConfidenceLevel confidence,
        @Nullable String duplicateIssueId,
        @Nullable String rationale,
        @Nullable GitHubIssueClosedStateReason stateReason,
        @Nullable Boolean suggest,
        GitHubIssueState value) {
    public GitHubIssueStateUpdateInput {
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, GitHubIssueEventConfidenceLevel::value)
                .value("duplicateIssueId", duplicateIssueId)
                .value("rationale", rationale)
                .value("stateReason", stateReason, GitHubIssueClosedStateReason::value)
                .value("suggest", suggest)
                .value("value", value, GitHubIssueState::value)
                .build();
    }
}
