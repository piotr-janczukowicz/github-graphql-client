package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubCloneProjectPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String jobStatusId();

    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectSelector, R> selection);
}
