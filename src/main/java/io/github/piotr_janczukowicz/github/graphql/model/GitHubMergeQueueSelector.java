package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMergeQueueSelector {

    <R extends @Nullable Object> @Nullable R configuration(
            Function<GitHubMergeQueueConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> entries(
            Paging paging, Function<GitHubMergeQueueEntrySelector, R> selection);

    String id();

    @Nullable Integer nextEntryEstimatedTimeToMerge();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    String url();
}
