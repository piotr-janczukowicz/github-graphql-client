package io.github.piotr_janczukowicz.github.graphql.model;

public interface RepositoryPlanFeaturesSelector {

    boolean codeowners();

    boolean draftPullRequests();

    int maximumAssignees();

    int maximumManualReviewRequests();

    boolean teamReviewRequests();
}
