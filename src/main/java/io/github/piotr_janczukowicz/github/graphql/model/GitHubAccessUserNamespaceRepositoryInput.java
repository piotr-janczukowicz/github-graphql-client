package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAccessUserNamespaceRepositoryInput(
        @Nullable String clientMutationId, String enterpriseId, String repositoryId) {
    public GitHubAccessUserNamespaceRepositoryInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
