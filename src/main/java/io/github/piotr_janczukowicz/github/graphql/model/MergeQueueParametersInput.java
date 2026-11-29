package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record MergeQueueParametersInput(
        Integer checkResponseTimeoutMinutes,
        MergeQueueGroupingStrategy groupingStrategy,
        Integer maxEntriesToBuild,
        Integer maxEntriesToMerge,
        MergeQueueMergeMethod mergeMethod,
        Integer minEntriesToMerge,
        Integer minEntriesToMergeWaitMinutes) {
    public MergeQueueParametersInput {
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
                .value("groupingStrategy", groupingStrategy, MergeQueueGroupingStrategy::value)
                .value("maxEntriesToBuild", maxEntriesToBuild)
                .value("maxEntriesToMerge", maxEntriesToMerge)
                .value("mergeMethod", mergeMethod, MergeQueueMergeMethod::value)
                .value("minEntriesToMerge", minEntriesToMerge)
                .value("minEntriesToMergeWaitMinutes", minEntriesToMergeWaitMinutes)
                .build();
    }
}
