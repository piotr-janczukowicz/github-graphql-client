package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubClearProjectV2ItemFieldValuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectV2Item(Function<GitHubProjectV2ItemSelector, R> selection);
}
