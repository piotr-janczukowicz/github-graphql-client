package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateLinkedBranchPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkedBranch(Function<GitHubLinkedBranchSelector, R> selection);
}
