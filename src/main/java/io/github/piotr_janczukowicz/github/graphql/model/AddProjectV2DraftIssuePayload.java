package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddProjectV2DraftIssuePayload(
        @Nullable List<String> assigneeIds,
        @Nullable String body,
        @Nullable String clientMutationId,
        String projectId,
        String title) {
    public AddProjectV2DraftIssuePayload {
        assigneeIds = ListUtils.copy(assigneeIds);
        requireNonNull(projectId, "projectId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeIds", assigneeIds)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("title", title)
                .build();
    }
}
