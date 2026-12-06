package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateCheckRunPayloadSelector {

    <R extends @Nullable Object> @Nullable R checkRun(Function<GitHubCheckRunSelector, R> selection);

    @Nullable String clientMutationId();
}
