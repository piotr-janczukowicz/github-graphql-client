package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateIssueFieldValuePayload(
        @Nullable String clientMutationId, IssueFieldCreateOrUpdateInput issueField, String issueId) {
    public CreateIssueFieldValuePayload {
        requireNonNull(issueField, "issueField");
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueField", issueField, IssueFieldCreateOrUpdateInput::toVariable)
                .value("issueId", issueId)
                .build();
    }
}
