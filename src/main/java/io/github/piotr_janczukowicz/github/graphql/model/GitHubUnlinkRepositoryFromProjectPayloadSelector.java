package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubUnlinkRepositoryFromProjectPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);
}
