package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateDeploymentInput(
        @Nullable Boolean autoMerge,
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String environment,
        @Nullable String payload,
        String refId,
        String repositoryId,
        @Nullable List<String> requiredContexts,
        @Nullable String task) {
    public GitHubCreateDeploymentInput {
        requireNonNull(refId, "refId");
        requireNonNull(repositoryId, "repositoryId");
        requiredContexts = ListUtils.copy(requiredContexts);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("autoMerge", autoMerge)
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("environment", environment)
                .value("payload", payload)
                .value("refId", refId)
                .value("repositoryId", repositoryId)
                .value("requiredContexts", requiredContexts)
                .value("task", task)
                .build();
    }
}
