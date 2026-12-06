package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemoveAssigneesFromAssignablePayloadSelector {

    <R extends @Nullable Object> @Nullable R assignable(Function<GitHubAssignableSelector, R> selection);

    @Nullable String clientMutationId();
}
