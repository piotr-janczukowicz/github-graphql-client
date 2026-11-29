package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record UnlinkRepositoryFromProjectPayload(
        @Nullable String clientMutationId, String projectId, String repositoryId) {
    public UnlinkRepositoryFromProjectPayload {
        requireNonNull(projectId, "projectId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
