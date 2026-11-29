package io.github.piotr_janczukowicz.github.graphql.model;

public interface CopilotCodeReviewParametersSelector {

    boolean reviewDraftPullRequests();

    boolean reviewOnPush();
}
