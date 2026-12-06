package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRemoveAssigneesFromAssignableInput(
        String assignableId,
        List<String> assigneeIds,
        @Nullable String clientMutationId) {
    public GitHubRemoveAssigneesFromAssignableInput {
        requireNonNull(assignableId, "assignableId");
        assigneeIds = ListUtils.copyOf(assigneeIds, "assigneeIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assignableId", assignableId)
                .value("assigneeIds", assigneeIds)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
