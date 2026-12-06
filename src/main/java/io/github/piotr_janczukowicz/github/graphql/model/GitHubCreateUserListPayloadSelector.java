package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateUserListPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R list(Function<GitHubUserListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R viewer(Function<GitHubUserSelector, R> selection);
}
