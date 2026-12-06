package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestStackSelector {

    String baseRefName();

    <R extends @Nullable Object> Connection<R> entries(
            Paging paging, Function<GitHubPullRequestStackEntrySelector, R> selection);

    String id();

    int number();

    int size();
}
