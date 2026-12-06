package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateIssuePayloadSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);
}
