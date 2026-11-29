package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record PendingIssueSuggestionRef(
        @Nullable String assigneeId,
        @Nullable String issueFieldId,
        @Nullable String issueTypeId,
        PendingIssueSuggestionKind kind,
        @Nullable String labelId) {
    public PendingIssueSuggestionRef {
        requireNonNull(kind, "kind");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeId", assigneeId)
                .value("issueFieldId", issueFieldId)
                .value("issueTypeId", issueTypeId)
                .value("kind", kind, PendingIssueSuggestionKind::value)
                .value("labelId", labelId)
                .build();
    }
}
