package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateIssueTypePayload(
        @Nullable String clientMutationId,
        @Nullable IssueTypeColor color,
        @Nullable String description,
        @Nullable Boolean isEnabled,
        String issueTypeId,
        @Nullable String name) {
    public UpdateIssueTypePayload {
        requireNonNull(issueTypeId, "issueTypeId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("color", color, IssueTypeColor::value)
                .value("description", description)
                .value("isEnabled", isEnabled)
                .value("issueTypeId", issueTypeId)
                .value("name", name)
                .build();
    }
}
