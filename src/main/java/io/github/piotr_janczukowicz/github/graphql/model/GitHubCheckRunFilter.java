package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCheckRunFilter(
        @Nullable Integer appId,
        @Nullable String checkName,
        @Nullable GitHubCheckRunType checkType,
        @Nullable List<GitHubCheckConclusionState> conclusions,
        @Nullable GitHubCheckStatusState status,
        @Nullable List<GitHubCheckStatusState> statuses) {
    public GitHubCheckRunFilter {
        conclusions = ListUtils.copy(conclusions);
        statuses = ListUtils.copy(statuses);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("appId", appId)
                .value("checkName", checkName)
                .value("checkType", checkType, GitHubCheckRunType::value)
                .values("conclusions", conclusions, GitHubCheckConclusionState::value)
                .value("status", status, GitHubCheckStatusState::value)
                .values("statuses", statuses, GitHubCheckStatusState::value)
                .build();
    }
}
