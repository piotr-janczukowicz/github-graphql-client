package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateIssueFieldValueInput(
        @Nullable String clientMutationId, GitHubIssueFieldCreateOrUpdateInput issueField, String issueId) {
    public GitHubCreateIssueFieldValueInput {
        requireNonNull(issueField, "issueField");
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueField", issueField, GitHubIssueFieldCreateOrUpdateInput::toVariable)
                .value("issueId", issueId)
                .build();
    }
}
