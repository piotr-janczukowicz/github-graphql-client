package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCloneTemplateRepositoryInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean includeAllBranches,
        String name,
        String ownerId,
        String repositoryId,
        GitHubRepositoryVisibility visibility) {
    public GitHubCloneTemplateRepositoryInput {
        requireNonNull(name, "name");
        requireNonNull(ownerId, "ownerId");
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(visibility, "visibility");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("includeAllBranches", includeAllBranches)
                .value("name", name)
                .value("ownerId", ownerId)
                .value("repositoryId", repositoryId)
                .value("visibility", visibility, GitHubRepositoryVisibility::value)
                .build();
    }
}
