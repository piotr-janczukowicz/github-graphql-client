package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CloseIssuePayload(
        @Nullable String clientMutationId,
        @Nullable IssueEventConfidenceLevel confidence,
        @Nullable String duplicateIssueId,
        @Nullable Boolean isSuggestion,
        String issueId,
        @Nullable String rationale,
        @Nullable IssueClosedStateReason stateReason) {
    public CloseIssuePayload {
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("confidence", confidence, IssueEventConfidenceLevel::value)
                .value("duplicateIssueId", duplicateIssueId)
                .value("isSuggestion", isSuggestion)
                .value("issueId", issueId)
                .value("rationale", rationale)
                .value("stateReason", stateReason, IssueClosedStateReason::value)
                .build();
    }
}
