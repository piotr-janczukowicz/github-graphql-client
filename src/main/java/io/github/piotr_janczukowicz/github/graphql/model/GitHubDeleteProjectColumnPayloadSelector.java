package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubDeleteProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String deletedColumnId();

    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectSelector, R> selection);
}
