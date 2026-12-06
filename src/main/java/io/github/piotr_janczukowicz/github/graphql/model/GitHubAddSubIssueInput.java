package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddSubIssueInput(
        @Nullable String clientMutationId,
        String issueId,
        @Nullable Boolean replaceParent,
        @Nullable String subIssueId,
        @Nullable String subIssueUrl) {
    public GitHubAddSubIssueInput {
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("replaceParent", replaceParent)
                .value("subIssueId", subIssueId)
                .value("subIssueUrl", subIssueUrl)
                .build();
    }
}
