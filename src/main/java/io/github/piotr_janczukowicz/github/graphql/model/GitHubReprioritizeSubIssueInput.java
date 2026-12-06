package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubReprioritizeSubIssueInput(
        @Nullable String afterId,
        @Nullable String beforeId,
        @Nullable String clientMutationId,
        String issueId,
        String subIssueId) {
    public GitHubReprioritizeSubIssueInput {
        requireNonNull(issueId, "issueId");
        requireNonNull(subIssueId, "subIssueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("afterId", afterId)
                .value("beforeId", beforeId)
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("subIssueId", subIssueId)
                .build();
    }
}
