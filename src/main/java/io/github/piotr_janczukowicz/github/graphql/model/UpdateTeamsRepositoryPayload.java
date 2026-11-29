package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateTeamsRepositoryPayload(
        @Nullable String clientMutationId, RepositoryPermission permission, String repositoryId, List<String> teamIds) {
    public UpdateTeamsRepositoryPayload {
        requireNonNull(permission, "permission");
        requireNonNull(repositoryId, "repositoryId");
        teamIds = ListUtils.copyOf(teamIds, "teamIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("permission", permission, RepositoryPermission::value)
                .value("repositoryId", repositoryId)
                .value("teamIds", teamIds)
                .build();
    }
}
