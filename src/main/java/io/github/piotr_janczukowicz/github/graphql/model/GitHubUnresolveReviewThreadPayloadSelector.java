package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnresolveReviewThreadPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R thread(Function<GitHubPullRequestReviewThreadSelector, R> selection);
}
