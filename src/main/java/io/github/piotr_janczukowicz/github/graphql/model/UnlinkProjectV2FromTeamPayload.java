package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UnlinkProjectV2FromTeamPayload(@Nullable String clientMutationId, String projectId, String teamId) {
    public UnlinkProjectV2FromTeamPayload {
        requireNonNull(projectId, "projectId");
        requireNonNull(teamId, "teamId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("teamId", teamId)
                .build();
    }
}
