package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAddEnterpriseOrganizationMemberPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> List<R> users(Function<GitHubUserSelector, R> selection);
}
