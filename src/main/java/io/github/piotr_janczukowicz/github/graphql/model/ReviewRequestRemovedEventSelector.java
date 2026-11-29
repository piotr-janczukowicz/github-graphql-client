package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ReviewRequestRemovedEventSelector {

    <R> @Nullable R actor(Function<ActorSelector, R> selection);

    Instant createdAt();

    String id();

    <R> R pullRequest(Function<PullRequestSelector, R> selection);

    <R> @Nullable R requestedReviewer(Function<RequestedReviewerSelector, R> selection);
}
