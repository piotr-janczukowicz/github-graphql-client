package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitHubSetIssueStatusPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issue(Function<GitHubIssueSelector, R> selection);
}
