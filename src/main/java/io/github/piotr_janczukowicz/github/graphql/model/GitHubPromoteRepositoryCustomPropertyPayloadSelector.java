package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPromoteRepositoryCustomPropertyPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            Function<GitHubRepositoryCustomPropertySelector, R> selection);
}
