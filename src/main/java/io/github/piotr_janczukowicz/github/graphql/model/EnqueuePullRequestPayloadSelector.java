package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface EnqueuePullRequestPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R mergeQueueEntry(Function<MergeQueueEntrySelector, R> selection);
}
