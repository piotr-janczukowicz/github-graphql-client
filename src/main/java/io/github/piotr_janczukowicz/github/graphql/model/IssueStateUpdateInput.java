package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueStateUpdateInput(
        @Nullable IssueEventConfidenceLevel confidence,
        @Nullable String duplicateIssueId,
        @Nullable String rationale,
        @Nullable IssueClosedStateReason stateReason,
        @Nullable Boolean suggest,
        IssueState value) {
    public IssueStateUpdateInput {
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, IssueEventConfidenceLevel::value)
                .value("duplicateIssueId", duplicateIssueId)
                .value("rationale", rationale)
                .value("stateReason", stateReason, IssueClosedStateReason::value)
                .value("suggest", suggest)
                .value("value", value, IssueState::value)
                .build();
    }
}
