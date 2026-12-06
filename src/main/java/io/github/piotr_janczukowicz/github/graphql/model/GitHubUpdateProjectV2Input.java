package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2Input(
        @Nullable String clientMutationId,
        @Nullable Boolean closed,
        String projectId,
        @Nullable Boolean isPublic,
        @Nullable String readme,
        @Nullable String shortDescription,
        @Nullable String title) {
    public GitHubUpdateProjectV2Input {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("closed", closed)
                .value("projectId", projectId)
                .value("public", isPublic)
                .value("readme", readme)
                .value("shortDescription", shortDescription)
                .value("title", title)
                .build();
    }
}
