package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CloneTemplateRepositoryPayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean includeAllBranches,
        String name,
        String ownerId,
        String repositoryId,
        RepositoryVisibility visibility) {
    public CloneTemplateRepositoryPayload {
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
                .value("visibility", visibility, RepositoryVisibility::value)
                .build();
    }
}
