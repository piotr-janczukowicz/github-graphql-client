package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubTransferIssueInput(
        @Nullable String clientMutationId,
        @Nullable Boolean createLabelsIfMissing,
        String issueId,
        String repositoryId) {
    public GitHubTransferIssueInput {
        requireNonNull(issueId, "issueId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("createLabelsIfMissing", createLabelsIfMissing)
                .value("issueId", issueId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
