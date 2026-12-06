package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubConvertProjectV2DraftIssueItemToIssueInput(
        @Nullable String clientMutationId, String itemId, String repositoryId) {
    public GitHubConvertProjectV2DraftIssueItemToIssueInput {
        requireNonNull(itemId, "itemId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
