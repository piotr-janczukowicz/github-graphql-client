package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UnresolveReviewThreadPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R thread(Function<PullRequestReviewThreadSelector, R> selection);
}
