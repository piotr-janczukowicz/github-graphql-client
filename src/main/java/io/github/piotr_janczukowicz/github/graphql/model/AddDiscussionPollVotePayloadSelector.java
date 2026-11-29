package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface AddDiscussionPollVotePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R pollOption(Function<DiscussionPollOptionSelector, R> selection);
}
