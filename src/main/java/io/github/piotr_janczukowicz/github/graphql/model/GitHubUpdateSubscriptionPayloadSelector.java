package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateSubscriptionPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R subscribable(Function<GitHubSubscribableSelector, R> selection);
}
