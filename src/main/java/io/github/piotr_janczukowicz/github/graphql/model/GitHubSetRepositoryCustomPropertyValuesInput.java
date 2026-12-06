package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubSetRepositoryCustomPropertyValuesInput(
        @Nullable String clientMutationId, List<GitHubCustomPropertyValueInput> properties, String repositoryId) {
    public GitHubSetRepositoryCustomPropertyValuesInput {
        properties = ListUtils.copyOf(properties, "properties");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("properties", properties, GitHubCustomPropertyValueInput::toVariable)
                .value("repositoryId", repositoryId)
                .build();
    }
}
