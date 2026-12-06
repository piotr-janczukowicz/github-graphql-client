package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMergeBranchPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R mergeCommit(Function<GitHubCommitSelector, R> selection);
}
