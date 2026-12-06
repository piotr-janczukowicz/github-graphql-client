package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2Collaborator(
        GitHubProjectV2Roles role,
        @Nullable String teamId,
        @Nullable String userId) {
    public GitHubProjectV2Collaborator {
        requireNonNull(role, "role");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("role", role, GitHubProjectV2Roles::value)
                .value("teamId", teamId)
                .value("userId", userId)
                .build();
    }
}
