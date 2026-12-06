package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubAddProjectCardInput(
        @Nullable String clientMutationId,
        @Nullable String contentId,
        @Nullable String note,
        String projectColumnId) {
    public GitHubAddProjectCardInput {
        requireNonNull(projectColumnId, "projectColumnId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("contentId", contentId)
                .value("note", note)
                .value("projectColumnId", projectColumnId)
                .build();
    }
}
