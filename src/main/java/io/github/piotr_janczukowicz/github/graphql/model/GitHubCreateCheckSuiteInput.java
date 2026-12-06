package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateCheckSuiteInput(@Nullable String clientMutationId, String headSha, String repositoryId) {
    public GitHubCreateCheckSuiteInput {
        requireNonNull(headSha, "headSha");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("headSha", headSha)
                .value("repositoryId", repositoryId)
                .build();
    }
}
