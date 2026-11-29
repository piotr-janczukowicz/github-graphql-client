package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DeclineTopicSuggestionPayloadSelector {

    @Nullable String clientMutationId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R topic(Function<TopicSelector, R> selection);
}
