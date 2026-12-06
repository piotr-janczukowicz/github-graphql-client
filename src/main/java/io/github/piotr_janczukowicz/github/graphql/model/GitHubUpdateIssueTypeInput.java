package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateIssueTypeInput(
        @Nullable String clientMutationId,
        @Nullable GitHubIssueTypeColor color,
        @Nullable String description,
        @Nullable Boolean isEnabled,
        String issueTypeId,
        @Nullable String name) {
    public GitHubUpdateIssueTypeInput {
        requireNonNull(issueTypeId, "issueTypeId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("color", color, GitHubIssueTypeColor::value)
                .value("description", description)
                .value("isEnabled", isEnabled)
                .value("issueTypeId", issueTypeId)
                .value("name", name)
                .build();
    }
}
