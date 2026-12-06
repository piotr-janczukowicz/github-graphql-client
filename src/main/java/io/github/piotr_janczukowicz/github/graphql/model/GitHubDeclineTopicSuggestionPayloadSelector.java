package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeclineTopicSuggestionPayloadSelector {

    @Nullable String clientMutationId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R topic(Function<GitHubTopicSelector, R> selection);
}
