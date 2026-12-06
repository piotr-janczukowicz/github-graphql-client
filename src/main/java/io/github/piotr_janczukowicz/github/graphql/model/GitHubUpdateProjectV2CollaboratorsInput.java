package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2CollaboratorsInput(
        @Nullable String clientMutationId, List<GitHubProjectV2Collaborator> collaborators, String projectId) {
    public GitHubUpdateProjectV2CollaboratorsInput {
        collaborators = ListUtils.copyOf(collaborators, "collaborators");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("collaborators", collaborators, GitHubProjectV2Collaborator::toVariable)
                .value("projectId", projectId)
                .build();
    }
}
