package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateIssueIssueTypeInput(
        @Nullable String clientMutationId,
        String issueId,
        @Nullable String issueTypeId) {
    public GitHubUpdateIssueIssueTypeInput {
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("issueTypeId", issueTypeId)
                .build();
    }
}
