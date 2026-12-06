package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubMergeQueueParametersInput(
        Integer checkResponseTimeoutMinutes,
        GitHubMergeQueueGroupingStrategy groupingStrategy,
        Integer maxEntriesToBuild,
        Integer maxEntriesToMerge,
        GitHubMergeQueueMergeMethod mergeMethod,
        Integer minEntriesToMerge,
        Integer minEntriesToMergeWaitMinutes) {
    public GitHubMergeQueueParametersInput {
        requireNonNull(checkResponseTimeoutMinutes, "checkResponseTimeoutMinutes");
        requireNonNull(groupingStrategy, "groupingStrategy");
        requireNonNull(maxEntriesToBuild, "maxEntriesToBuild");
        requireNonNull(maxEntriesToMerge, "maxEntriesToMerge");
        requireNonNull(mergeMethod, "mergeMethod");
        requireNonNull(minEntriesToMerge, "minEntriesToMerge");
        requireNonNull(minEntriesToMergeWaitMinutes, "minEntriesToMergeWaitMinutes");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("checkResponseTimeoutMinutes", checkResponseTimeoutMinutes)
                .value("groupingStrategy", groupingStrategy, GitHubMergeQueueGroupingStrategy::value)
                .value("maxEntriesToBuild", maxEntriesToBuild)
                .value("maxEntriesToMerge", maxEntriesToMerge)
                .value("mergeMethod", mergeMethod, GitHubMergeQueueMergeMethod::value)
                .value("minEntriesToMerge", minEntriesToMerge)
                .value("minEntriesToMergeWaitMinutes", minEntriesToMergeWaitMinutes)
                .build();
    }
}
