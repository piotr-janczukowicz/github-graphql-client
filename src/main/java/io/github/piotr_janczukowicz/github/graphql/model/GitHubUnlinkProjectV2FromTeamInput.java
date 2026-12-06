package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUnlinkProjectV2FromTeamInput(@Nullable String clientMutationId, String projectId, String teamId) {
    public GitHubUnlinkProjectV2FromTeamInput {
        requireNonNull(projectId, "projectId");
        requireNonNull(teamId, "teamId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("teamId", teamId)
                .build();
    }
}
