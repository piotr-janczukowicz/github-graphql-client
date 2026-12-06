package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubIssueDependenciesSummarySelector {

    int blockedBy();

    int blocking();

    int totalBlockedBy();

    int totalBlocking();
}
