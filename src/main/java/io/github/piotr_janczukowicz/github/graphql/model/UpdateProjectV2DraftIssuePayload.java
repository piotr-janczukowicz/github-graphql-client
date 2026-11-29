package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2DraftIssuePayload(
        @Nullable List<String> assigneeIds,
        @Nullable String body,
        @Nullable String clientMutationId,
        String draftIssueId,
        @Nullable String title) {
    public UpdateProjectV2DraftIssuePayload {
        assigneeIds = ListUtils.copy(assigneeIds);
        requireNonNull(draftIssueId, "draftIssueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeIds", assigneeIds)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("draftIssueId", draftIssueId)
                .value("title", title)
                .build();
    }
}
