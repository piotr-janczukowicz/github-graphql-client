package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateCommitOnBranchPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ref(Function<GitHubRefSelector, R> selection);
}
