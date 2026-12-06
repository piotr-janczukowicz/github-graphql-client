package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeleteProjectV2ViewPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectV2View(Function<GitHubProjectV2ViewSelector, R> selection);
}
