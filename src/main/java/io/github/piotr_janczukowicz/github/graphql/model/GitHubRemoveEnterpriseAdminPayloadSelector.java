package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemoveEnterpriseAdminPayloadSelector {

    <R extends @Nullable Object> @Nullable R admin(Function<GitHubUserSelector, R> selection);

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    @Nullable String message();

    <R extends @Nullable Object> @Nullable R viewer(Function<GitHubUserSelector, R> selection);
}
