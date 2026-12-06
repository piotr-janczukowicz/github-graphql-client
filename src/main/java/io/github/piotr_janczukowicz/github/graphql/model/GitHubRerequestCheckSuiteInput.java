package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRerequestCheckSuiteInput(
        String checkSuiteId, @Nullable String clientMutationId, String repositoryId) {
    public GitHubRerequestCheckSuiteInput {
        requireNonNull(checkSuiteId, "checkSuiteId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("checkSuiteId", checkSuiteId)
                .value("clientMutationId", clientMutationId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
