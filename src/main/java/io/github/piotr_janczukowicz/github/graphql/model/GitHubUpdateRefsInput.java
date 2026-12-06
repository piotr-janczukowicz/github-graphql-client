package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateRefsInput(
        @Nullable String clientMutationId, List<GitHubRefUpdate> refUpdates, String repositoryId) {
    public GitHubUpdateRefsInput {
        refUpdates = ListUtils.copyOf(refUpdates, "refUpdates");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("refUpdates", refUpdates, GitHubRefUpdate::toVariable)
                .value("repositoryId", repositoryId)
                .build();
    }
}
