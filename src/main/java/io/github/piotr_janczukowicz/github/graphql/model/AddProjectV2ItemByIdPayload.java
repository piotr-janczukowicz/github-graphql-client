package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddProjectV2ItemByIdPayload(@Nullable String clientMutationId, String contentId, String projectId) {
    public AddProjectV2ItemByIdPayload {
        requireNonNull(contentId, "contentId");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("contentId", contentId)
                .value("projectId", projectId)
                .build();
    }
}
