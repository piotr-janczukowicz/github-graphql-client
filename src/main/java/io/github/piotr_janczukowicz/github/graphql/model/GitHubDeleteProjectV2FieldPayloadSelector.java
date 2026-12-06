package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeleteProjectV2FieldPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectV2Field(
            Function<GitHubProjectV2FieldConfigurationSelector, R> selection);
}
