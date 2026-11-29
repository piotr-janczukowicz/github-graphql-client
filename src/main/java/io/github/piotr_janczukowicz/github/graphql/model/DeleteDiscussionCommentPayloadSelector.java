package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DeleteDiscussionCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R comment(Function<DiscussionCommentSelector, R> selection);
}
