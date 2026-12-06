package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubCopilotCodeReviewParametersSelector {

    boolean reviewDraftPullRequests();

    boolean reviewOnPush();
}
