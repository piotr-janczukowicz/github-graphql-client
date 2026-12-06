package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String message();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);
}
