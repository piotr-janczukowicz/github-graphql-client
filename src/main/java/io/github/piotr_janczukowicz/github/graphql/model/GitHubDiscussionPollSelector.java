package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDiscussionPollSelector {

    <R extends @Nullable Object> @Nullable R discussion(Function<GitHubDiscussionSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> options(
            Paging paging,
            GitHubDiscussionPollOptionsFilter filter,
            Function<GitHubDiscussionPollOptionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> options(
            Paging paging, Function<GitHubDiscussionPollOptionSelector, R> selection);

    String question();

    int totalVoteCount();

    boolean viewerCanVote();

    boolean viewerHasVoted();
}
