package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeploymentReviewSelector {

    String comment();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, Function<GitHubEnvironmentSelector, R> selection);

    String id();

    GitHubDeploymentReviewState state();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
