package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateIssueCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R issueComment(Function<GitHubIssueCommentSelector, R> selection);
}
