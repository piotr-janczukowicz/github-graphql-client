package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubPromoteRepositoryCustomPropertyInput(
        @Nullable String clientMutationId, String repositoryCustomPropertyId) {
    public GitHubPromoteRepositoryCustomPropertyInput {
        requireNonNull(repositoryCustomPropertyId, "repositoryCustomPropertyId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("repositoryCustomPropertyId", repositoryCustomPropertyId)
                .build();
    }
}
