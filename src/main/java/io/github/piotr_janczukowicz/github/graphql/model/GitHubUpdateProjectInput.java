package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubUpdateProjectInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable String name,
        String projectId,
        @Nullable Boolean isPublic,
        @Nullable GitHubProjectState state) {
    public GitHubUpdateProjectInput {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("projectId", projectId)
                .value("public", isPublic)
                .value("state", state, GitHubProjectState::value)
                .build();
    }
}
