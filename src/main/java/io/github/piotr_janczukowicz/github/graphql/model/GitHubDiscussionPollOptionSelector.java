package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDiscussionPollOptionSelector {

    String id();

    String option();

    <R extends @Nullable Object> @Nullable R poll(Function<GitHubDiscussionPollSelector, R> selection);

    int totalVoteCount();

    boolean viewerHasVoted();
}
