package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateOrganizationWebCommitSignoffSettingPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String message();

    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);
}
