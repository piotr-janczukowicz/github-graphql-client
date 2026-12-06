package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRemovePullRequestCreationCapBypassUsersInput(
        @Nullable String clientMutationId, String repositoryId, List<String> userIds) {
    public GitHubRemovePullRequestCreationCapBypassUsersInput {
        requireNonNull(repositoryId, "repositoryId");
        userIds = ListUtils.copyOf(userIds, "userIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("repositoryId", repositoryId)
                .value("userIds", userIds)
                .build();
    }
}
