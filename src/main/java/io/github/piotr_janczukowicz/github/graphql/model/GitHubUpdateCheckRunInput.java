package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateCheckRunInput(
        @Nullable List<GitHubCheckRunAction> actions,
        String checkRunId,
        @Nullable String clientMutationId,
        @Nullable Instant completedAt,
        @Nullable GitHubCheckConclusionState conclusion,
        @Nullable String detailsUrl,
        @Nullable String externalId,
        @Nullable String name,
        @Nullable GitHubCheckRunOutput output,
        String repositoryId,
        @Nullable Instant startedAt,
        @Nullable GitHubRequestableCheckStatusState status) {
    public GitHubUpdateCheckRunInput {
        actions = ListUtils.copy(actions);
        requireNonNull(checkRunId, "checkRunId");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("actions", actions, GitHubCheckRunAction::toVariable)
                .value("checkRunId", checkRunId)
                .value("clientMutationId", clientMutationId)
                .value("completedAt", completedAt, Object::toString)
                .value("conclusion", conclusion, GitHubCheckConclusionState::value)
                .value("detailsUrl", detailsUrl)
                .value("externalId", externalId)
                .value("name", name)
                .value("output", output, GitHubCheckRunOutput::toVariable)
                .value("repositoryId", repositoryId)
                .value("startedAt", startedAt, Object::toString)
                .value("status", status, GitHubRequestableCheckStatusState::value)
                .build();
    }
}
