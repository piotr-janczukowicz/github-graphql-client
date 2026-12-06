package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubUpdateProjectCardInput(
        @Nullable String clientMutationId,
        @Nullable Boolean isArchived,
        @Nullable String note,
        String projectCardId) {
    public GitHubUpdateProjectCardInput {
        requireNonNull(projectCardId, "projectCardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("isArchived", isArchived)
                .value("note", note)
                .value("projectCardId", projectCardId)
                .build();
    }
}
