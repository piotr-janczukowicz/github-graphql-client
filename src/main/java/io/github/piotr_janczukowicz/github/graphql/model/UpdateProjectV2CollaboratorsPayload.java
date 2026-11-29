package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2CollaboratorsPayload(
        @Nullable String clientMutationId, List<ProjectV2Collaborator> collaborators, String projectId) {
    public UpdateProjectV2CollaboratorsPayload {
        collaborators = ListUtils.copyOf(collaborators, "collaborators");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("collaborators", collaborators, ProjectV2Collaborator::toVariable)
                .value("projectId", projectId)
                .build();
    }
}
