package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSuggestedReviewerSelector {

    boolean isAuthor();

    boolean isCommenter();

    <R extends @Nullable Object> R reviewer(Function<GitHubUserSelector, R> selection);
}
