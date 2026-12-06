package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubPendingIssueSuggestionRef(
        @Nullable String assigneeId,
        @Nullable String issueFieldId,
        @Nullable String issueTypeId,
        GitHubPendingIssueSuggestionKind kind,
        @Nullable String labelId) {
    public GitHubPendingIssueSuggestionRef {
        requireNonNull(kind, "kind");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeId", assigneeId)
                .value("issueFieldId", issueFieldId)
                .value("issueTypeId", issueTypeId)
                .value("kind", kind, GitHubPendingIssueSuggestionKind::value)
                .value("labelId", labelId)
                .build();
    }
}
