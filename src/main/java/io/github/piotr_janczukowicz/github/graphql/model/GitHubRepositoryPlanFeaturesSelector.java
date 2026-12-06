package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubRepositoryPlanFeaturesSelector {

    boolean codeowners();

    boolean draftPullRequests();

    int maximumAssignees();

    int maximumManualReviewRequests();

    boolean teamReviewRequests();
}
