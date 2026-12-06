package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateIssueTypePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issueType(Function<GitHubIssueTypeSelector, R> selection);
}
