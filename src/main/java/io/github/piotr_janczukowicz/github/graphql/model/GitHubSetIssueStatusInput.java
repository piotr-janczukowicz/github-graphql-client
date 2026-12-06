package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitHubSetIssueStatusInput(
        @Nullable String clientMutationId, @Nullable String duplicateIssueId, String issueId, String statusId) {
    public GitHubSetIssueStatusInput {
        requireNonNull(issueId, "issueId");
        requireNonNull(statusId, "statusId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("duplicateIssueId", duplicateIssueId)
                .value("issueId", issueId)
                .value("statusId", statusId)
                .build();
    }
}
