package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUnmarkFileAsViewedInput(@Nullable String clientMutationId, String path, String pullRequestId) {
    public GitHubUnmarkFileAsViewedInput {
        requireNonNull(path, "path");
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("path", path)
                .value("pullRequestId", pullRequestId)
                .build();
    }
}
