package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubConvertProjectCardNoteToIssueInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        String projectCardId,
        String repositoryId,
        @Nullable String title) {
    public GitHubConvertProjectCardNoteToIssueInput {
        requireNonNull(projectCardId, "projectCardId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("projectCardId", projectCardId)
                .value("repositoryId", repositoryId)
                .value("title", title)
                .build();
    }
}
