package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2Collaborator(
        ProjectV2Roles role,
        @Nullable String teamId,
        @Nullable String userId) {
    public ProjectV2Collaborator {
        requireNonNull(role, "role");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("role", role, ProjectV2Roles::value)
                .value("teamId", teamId)
                .value("userId", userId)
                .build();
    }
}
