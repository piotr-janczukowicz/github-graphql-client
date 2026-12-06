package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateIssueTypeInput(
        @Nullable String clientMutationId,
        @Nullable GitHubIssueTypeColor color,
        @Nullable String description,
        Boolean isEnabled,
        String name,
        String ownerId) {
    public GitHubCreateIssueTypeInput {
        requireNonNull(isEnabled, "isEnabled");
        requireNonNull(name, "name");
        requireNonNull(ownerId, "ownerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("color", color, GitHubIssueTypeColor::value)
                .value("description", description)
                .value("isEnabled", isEnabled)
                .value("name", name)
                .value("ownerId", ownerId)
                .build();
    }
}
