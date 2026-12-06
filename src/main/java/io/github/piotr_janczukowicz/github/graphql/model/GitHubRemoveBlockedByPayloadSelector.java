package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemoveBlockedByPayloadSelector {

    <R extends @Nullable Object> @Nullable R blockingIssue(Function<GitHubIssueSelector, R> selection);

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);
}
