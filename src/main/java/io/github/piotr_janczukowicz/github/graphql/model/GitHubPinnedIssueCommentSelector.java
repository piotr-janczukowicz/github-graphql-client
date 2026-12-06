package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPinnedIssueCommentSelector {

    @Nullable Integer databaseId();

    @Nullable BigInteger fullDatabaseId();

    String id();

    <R extends @Nullable Object> R issue(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> R issueComment(Function<GitHubIssueCommentSelector, R> selection);

    Instant pinnedAt();

    <R extends @Nullable Object> R pinnedBy(Function<GitHubActorSelector, R> selection);
}
