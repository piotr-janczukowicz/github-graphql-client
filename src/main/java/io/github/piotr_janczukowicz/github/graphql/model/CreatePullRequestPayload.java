package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreatePullRequestPayload(
        String baseRefName,
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable Boolean draft,
        String headRefName,
        @Nullable String headRepositoryId,
        @Nullable Boolean maintainerCanModify,
        String repositoryId,
        String title) {
    public CreatePullRequestPayload {
        requireNonNull(baseRefName, "baseRefName");
        requireNonNull(headRefName, "headRefName");
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("baseRefName", baseRefName)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("draft", draft)
                .value("headRefName", headRefName)
                .value("headRepositoryId", headRepositoryId)
                .value("maintainerCanModify", maintainerCanModify)
                .value("repositoryId", repositoryId)
                .value("title", title)
                .build();
    }
}
