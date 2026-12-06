package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubWorkflowSelector {

    Instant createdAt();

    @Nullable Integer databaseId();

    String id();

    String name();

    String resourcePath();

    <R extends @Nullable Object> Connection<R> runs(
            Paging paging, GitHubWorkflowRunsFilter filter, Function<GitHubWorkflowRunSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runs(Paging paging, Function<GitHubWorkflowRunSelector, R> selection);

    GitHubWorkflowState state();

    Instant updatedAt();

    String url();
}
