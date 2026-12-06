package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubDeleteProjectCardPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R column(Function<GitHubProjectColumnSelector, R> selection);

    @Nullable String deletedCardId();
}
