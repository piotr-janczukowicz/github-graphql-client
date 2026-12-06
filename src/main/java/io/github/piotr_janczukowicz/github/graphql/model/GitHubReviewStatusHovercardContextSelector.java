package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubReviewStatusHovercardContextSelector {

    String message();

    String octicon();

    @Nullable GitHubPullRequestReviewDecision reviewDecision();
}
