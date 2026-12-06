package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubStatusCheckRollupSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contexts(
            Paging paging, Function<GitHubStatusCheckRollupContextSelector, R> selection);

    String id();

    GitHubStatusState state();
}
