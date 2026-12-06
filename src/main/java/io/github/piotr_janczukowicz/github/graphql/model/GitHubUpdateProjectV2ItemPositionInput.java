package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2ItemPositionInput(
        @Nullable OptionalNull<String> afterId, @Nullable String clientMutationId, String itemId, String projectId) {
    public GitHubUpdateProjectV2ItemPositionInput {
        requireNonNull(itemId, "itemId");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .clearable("afterId", afterId)
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("projectId", projectId)
                .build();
    }
}
