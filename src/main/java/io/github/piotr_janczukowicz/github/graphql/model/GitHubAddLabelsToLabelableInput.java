package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddLabelsToLabelableInput(
        @Nullable String clientMutationId,
        @Nullable List<String> labelIds,
        String labelableId,
        @Nullable List<GitHubLabelUpdateInput> labels) {
    public GitHubAddLabelsToLabelableInput {
        labelIds = ListUtils.copy(labelIds);
        requireNonNull(labelableId, "labelableId");
        labels = ListUtils.copy(labels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("labelIds", labelIds)
                .value("labelableId", labelableId)
                .values("labels", labels, GitHubLabelUpdateInput::toVariable)
                .build();
    }
}
