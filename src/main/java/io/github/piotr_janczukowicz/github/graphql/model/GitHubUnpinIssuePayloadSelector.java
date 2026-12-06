package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnpinIssuePayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String id();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);
}
