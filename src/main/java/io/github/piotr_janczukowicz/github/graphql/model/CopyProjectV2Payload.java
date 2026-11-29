package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CopyProjectV2Payload(
        @Nullable String clientMutationId,
        @Nullable Boolean includeDraftIssues,
        String ownerId,
        String projectId,
        String title) {
    public CopyProjectV2Payload {
        requireNonNull(ownerId, "ownerId");
        requireNonNull(projectId, "projectId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("includeDraftIssues", includeDraftIssues)
                .value("ownerId", ownerId)
                .value("projectId", projectId)
                .value("title", title)
                .build();
    }
}
