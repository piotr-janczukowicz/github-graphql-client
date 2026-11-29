package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateProjectV2Payload(
        @Nullable String clientMutationId,
        String ownerId,
        @Nullable String repositoryId,
        @Nullable String teamId,
        String title) {
    public CreateProjectV2Payload {
        requireNonNull(ownerId, "ownerId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ownerId", ownerId)
                .value("repositoryId", repositoryId)
                .value("teamId", teamId)
                .value("title", title)
                .build();
    }
}
