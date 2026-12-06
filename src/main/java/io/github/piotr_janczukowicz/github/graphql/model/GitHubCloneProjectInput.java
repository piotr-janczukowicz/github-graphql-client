package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubCloneProjectInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        Boolean includeWorkflows,
        String name,
        @Nullable Boolean isPublic,
        String sourceId,
        String targetOwnerId) {
    public GitHubCloneProjectInput {
        requireNonNull(includeWorkflows, "includeWorkflows");
        requireNonNull(name, "name");
        requireNonNull(sourceId, "sourceId");
        requireNonNull(targetOwnerId, "targetOwnerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("includeWorkflows", includeWorkflows)
                .value("name", name)
                .value("public", isPublic)
                .value("sourceId", sourceId)
                .value("targetOwnerId", targetOwnerId)
                .build();
    }
}
