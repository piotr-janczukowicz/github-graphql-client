package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdatePullRequestPayload(
        @Nullable List<String> assigneeIds,
        @Nullable String baseRefName,
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable List<String> labelIds,
        @Nullable Boolean maintainerCanModify,
        @Nullable String milestoneId,
        @Nullable List<String> projectIds,
        String pullRequestId,
        @Nullable PullRequestUpdateState state,
        @Nullable String title) {
    public UpdatePullRequestPayload {
        assigneeIds = ListUtils.copy(assigneeIds);
        labelIds = ListUtils.copy(labelIds);
        projectIds = ListUtils.copy(projectIds);
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeIds", assigneeIds)
                .value("baseRefName", baseRefName)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("labelIds", labelIds)
                .value("maintainerCanModify", maintainerCanModify)
                .value("milestoneId", milestoneId)
                .value("projectIds", projectIds)
                .value("pullRequestId", pullRequestId)
                .value("state", state, PullRequestUpdateState::value)
                .value("title", title)
                .build();
    }
}
