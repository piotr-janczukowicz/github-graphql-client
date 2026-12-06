package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubLabelableSelector {

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubLabelableLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    boolean viewerCanLabel();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
