package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2Payload(
        @Nullable String clientMutationId,
        @Nullable Boolean closed,
        String projectId,
        @Nullable Boolean publicValue,
        @Nullable String readme,
        @Nullable String shortDescription,
        @Nullable String title) {
    public UpdateProjectV2Payload {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("closed", closed)
                .value("projectId", projectId)
                .value("public", publicValue)
                .value("readme", readme)
                .value("shortDescription", shortDescription)
                .value("title", title)
                .build();
    }
}
