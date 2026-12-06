package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubStatusSelector {

    <R extends @Nullable Object> Connection<R> combinedContexts(
            Paging paging, Function<GitHubStatusCheckRollupContextSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R context(String name, Function<GitHubStatusContextSelector, R> selection);

    <R extends @Nullable Object> List<R> contexts(Function<GitHubStatusContextSelector, R> selection);

    String id();

    GitHubStatusState state();
}
