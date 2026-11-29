package io.github.piotr_janczukowicz.github.graphql.model;

public interface IssueDependenciesSummarySelector {

    int blockedBy();

    int blocking();

    int totalBlockedBy();

    int totalBlocking();
}
